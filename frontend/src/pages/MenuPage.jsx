import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import API from "../services/api";

function MenuPage() {

    const { tableId } = useParams();

    const [menuItems, setMenuItems] = useState([]);

    const [cart, setCart] = useState([]);

    useEffect(() => {

        fetchMenu();

    }, []);

    const fetchMenu = async () => {

        try {

            const response =
                await API.get(`/tables/${tableId}/menu`);

            setMenuItems(response.data);

        } catch (error) {

            console.error("Error fetching menu:", error);
        }
    };

    // Add Item To Cart
    const addToCart = (item) => {

        const existingItem =
            cart.find(cartItem => cartItem.id === item.id);

        if (existingItem) {

            const updatedCart = cart.map(cartItem =>

                cartItem.id === item.id
                    ? {
                        ...cartItem,
                        quantity: cartItem.quantity + 1
                    }
                    : cartItem
            );

            setCart(updatedCart);

        } else {

            setCart([
                ...cart,
                {
                    ...item,
                    quantity: 1
                }
            ]);
        }
    };

    // Calculate Total
    const calculateTotal = () => {

        return cart.reduce(
            (total, item) =>
                total + item.price * item.quantity,
            0
        );
    };

    // Place Order
    const placeOrder = async () => {

        try {

            const orderData = {

                tableId: Number(tableId),

                items: cart.map(item => ({

                    menuItemId: item.id,

                    quantity: item.quantity
                }))
            };

            const response =
                await API.post("/orders", orderData);

            alert("Order Placed Successfully!");

            console.log(response.data);

            setCart([]);

        } catch (error) {

            console.error("Error placing order:", error);

            alert("Failed to place order");
        }
    };

    return (

        <div style={{ padding: "20px" }}>

            <h1>Restaurant Menu</h1>

            <h3>Table Number: {tableId}</h3>

            {/* MENU ITEMS */}

            <div>

                {menuItems.map((item) => (

                    <div
                        key={item.id}
                        style={{
                            border: "1px solid gray",
                            padding: "10px",
                            marginBottom: "10px",
                            borderRadius: "8px"
                        }}
                    >

                        <h2>{item.name}</h2>

                        <p>{item.description}</p>

                        <p>Category: {item.category}</p>

                        <p>Price: ₹{item.price}</p>

                        <button
                            onClick={() => addToCart(item)}
                        >
                            Add To Cart
                        </button>

                    </div>
                ))}

            </div>

            {/* CART */}

            <div
                style={{
                    marginTop: "40px",
                    borderTop: "2px solid black",
                    paddingTop: "20px"
                }}
            >

                <h2>Cart</h2>

                {cart.length === 0 ? (
                    <p>Cart is empty</p>
                ) : (
                    <div>

                        {cart.map((item) => (

                            <div key={item.id}>

                                <p>
                                    {item.name}
                                    {" "}x{" "}
                                    {item.quantity}
                                    {" "}=
                                    ₹{item.price * item.quantity}
                                </p>

                            </div>
                        ))}

                        <h3>
                            Total: ₹{calculateTotal()}
                        </h3>

                        <button
                            onClick={placeOrder}
                        >
                            Place Order
                        </button>

                    </div>
                )}

            </div>
        </div>
    );
}

export default MenuPage;