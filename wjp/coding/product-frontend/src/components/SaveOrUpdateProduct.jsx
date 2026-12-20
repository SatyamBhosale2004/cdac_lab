import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import {
  addNewProduct,
  getProductById,
  updateProduct,
} from "../services/ProductService";

const CATEGORIES = ["SHOES", "TOYS", "OILS", "GARMENTS"];

const SaveOrUpdateProduct = () => {
  const [name, setName] = useState("");
  const [description, setDescription] = useState("");
  const [manufactureDate, setManufactureDate] = useState("");
  const [price, setPrice] = useState("");
  const [availableQuantity, setAvailableQuantity] = useState("");
  const [category, setCategory] = useState("");

  const navigate = useNavigate();
  const { id } = useParams(); // Undefined on /add-product, defined on /edit-product/:id

  // Runs in Edit mode to pre-fill form fields from Spring Boot
  useEffect(() => {
    if (id) {
      getProductById(id)
        .then((response) => {
          const p = response.data;
          setName(p.name);
          setDescription(p.description);
          setManufactureDate(p.manufactureDate);
          setPrice(p.price);
          setAvailableQuantity(p.availableQuantity);
          setCategory(p.category);
        })
        .catch((error) => {
          console.error("Error loading product:", error);
        });
    }
  }, [id]);

  function handleSubmit(e) {
    e.preventDefault(); // Stops browser from refreshing the page

    const product = {
      name,
      description,
      manufactureDate,
      price: Number(price),
      availableQuantity: Number(availableQuantity),
      category,
      status: true, // Ensures newly added/updated product stays active
    };

    if (id) {
      updateProduct(id, product)
        .then(() => navigate("/products"))
        .catch((error) => console.error("Update failed:", error));
    } else {
      addNewProduct(product)
        .then(() => navigate("/products"))
        .catch((error) => console.error("Add failed:", error));
    }
  }

  return (
    <div>
      <h2>{id ? "Edit Product" : "Add New Product"}</h2>

      <form onSubmit={handleSubmit}>
        <div>
          <label>Name: </label>
          <input
            type="text"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </div>
        <br />
        <div>
          <label>Description: </label>
          <input
            type="text"
            value={description}
            onChange={(e) => setDescription(e.target.value)}
            required
          />
        </div>
        <br />
        <div>
          <label>Manufacture Date: </label>
          <input
            type="date"
            value={manufactureDate}
            onChange={(e) => setManufactureDate(e.target.value)}
            required
          />
        </div>
        <br />
        <div>
          <label>Price: </label>
          <input
            type="number"
            step="0.01"
            value={price}
            onChange={(e) => setPrice(e.target.value)}
            required
          />
        </div>
        <br />
        <div>
          <label>Available Quantity: </label>
          <input
            type="number"
            value={availableQuantity}
            onChange={(e) => setAvailableQuantity(e.target.value)}
            required
          />
        </div>
        <br />
        <div>
          <label>Category: </label>
          <select
            value={category}
            onChange={(e) => setCategory(e.target.value)}
            required
          >
            <option value="">-- Select Category --</option>
            {CATEGORIES.map((cat) => (
              <option key={cat} value={cat}>
                {cat}
              </option>
            ))}
          </select>
        </div>
        <br />
        <button type="submit">{id ? "Update" : "Save"}</button>{" "}
        <button type="button" onClick={() => navigate("/products")}>
          Cancel
        </button>
      </form>
    </div>
  );
};

export default SaveOrUpdateProduct;
