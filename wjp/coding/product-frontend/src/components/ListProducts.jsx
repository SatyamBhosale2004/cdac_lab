import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { deleteProductById, getAllProducts } from "../services/ProductService";

const ListProducts = () => {
  const [products, setProducts] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    getProducts();
  }, []);

  function getProducts() {
    getAllProducts()
      .then((response) => {
        setProducts(response.data);
      })
      .catch((error) => {
        console.error("Error fetching products:", error);
      });
  }

  function handleDelete(id) {
    if (!window.confirm("Delete this product?")) return;

    deleteProductById(id)
      .then((response) => {
        console.log("Deleted:", response.data);
        getProducts(); // Re-fetch active list from backend
      })
      .catch((error) => {
        console.error("Error deleting product:", error);
      });
  }

  return (
    <div>
      <h2>Products List</h2>

      <button onClick={() => navigate("/add-product")}>Add New Product</button>

      <br />
      <br />

      {products.length === 0 ? (
        <p>No products found.</p>
      ) : (
        <table border="1" cellPadding="8">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Description</th>
              <th>Category</th>
              <th>Price</th>
              <th>Quantity</th>
              <th>Mfg Date</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {products.map((product) => (
              <tr key={product.id}>
                <td>{product.id}</td>
                <td>{product.name}</td>
                <td>{product.description}</td>
                <td>{product.category}</td>
                <td>{product.price}</td>
                <td>{product.availableQuantity}</td>
                <td>{product.manufactureDate}</td>
                <td>
                  <button
                    onClick={() => navigate(`/edit-product/${product.id}`)}
                  >
                    Edit
                  </button>{" "}
                  <button onClick={() => handleDelete(product.id)}>
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
};

export default ListProducts;
