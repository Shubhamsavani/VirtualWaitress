import { useEffect, useState } from "react";
import API from "../services/api";

function OrdersPage() {

    const [orders, setOrders] = useState([]);

    useEffect(() => {

        fetchOrders();

    }, []);

    // Fetch Orders
    const fetchOrders = async () => {

        try {

            const response =
                await API.get("/orders");

            const sortedOrders = response.data.sort((a, b) => {

                const statusPriority = {
                    pending: 1,
                    preparing: 2,
                    completed: 3
                };

                return (
                    statusPriority[a.status?.toLowerCase()] -
                    statusPriority[b.status?.toLowerCase()]
                );
            });

            setOrders(sortedOrders);

        } catch (error) {

            console.error("Error fetching orders:", error);
        }
    };

    // Update Order Status
    const updateOrderStatus = async (orderId, status) => {

        try {

            await API.put(
                `/orders/${orderId}/status?status=${status}`
            );

            alert("Order status updated!");

            fetchOrders();

        } catch (error) {

            console.error("Error updating order status:", error);
        }
    };

    return (

        <div style={{ padding: "20px" }}>

            <h1>Restaurant Orders Dashboard</h1>

            {orders.length === 0 ? (

                <p>No orders available</p>

            ) : (

                orders.map((order) => (

                    <div
                        key={order.id}
                        style={{
                            border: "1px solid gray",
                            padding: "15px",
                            marginBottom: "15px",
                            borderRadius: "8px"
                        }}
                    >

                        <h2>Order #{order.id}</h2>

                        <p>
                            Table:
                            {" "}
                            {order.resturantTable?.tableNumber}
                        </p>

                        <p>
                            Status:
                            {" "}
                            <strong>{order.status}</strong>
                        </p>

                        <p>
                            Total Amount:
                            {" "}
                            ₹{order.totalAmount}
                        </p>

                        <p>
                            Created At:
                            {" "}
                            {order.createdAt}
                        </p>

                        <h3>Items:</h3>

                        {order.orderItems?.map((item) => (

                            <div
                                key={item.id}
                                style={{
                                    marginLeft: "20px"
                                }}
                            >

                                <p>
                                    {item.menuItem?.name}
                                    {" "}x{" "}
                                    {item.quantity}
                                </p>

                            </div>
                        ))}

<div style={{ marginTop: "10px" }}>

    {/* PENDING → show both buttons */}

    {order.status?.toLowerCase() === "pending" && (

        <>

            <button
                onClick={() =>
                    updateOrderStatus(
                        order.id,
                        "PREPARING"
                    )
                }
            >
                PREPARING
            </button>

            <button
                onClick={() =>
                    updateOrderStatus(
                        order.id,
                        "COMPLETED"
                    )
                }
                style={{
                    marginLeft: "10px"
                }}
            >
                COMPLETED
            </button>

        </>
    )}

    {/* PREPARING → show only completed */}

    {order.status?.toLowerCase() === "preparing" && (

        <button
            onClick={() =>
                updateOrderStatus(
                    order.id,
                    "COMPLETED"
                )
            }
        >
            COMPLETED
        </button>
    )}

    {/* COMPLETED → no buttons */}

</div>

                    </div>
                ))
            )}

        </div>
    );
}

export default OrdersPage;