import { BrowserRouter, Routes, Route } from "react-router-dom";
import ListProducts from "./components/ListProducts";
import SaveOrUpdateProduct from "./components/SaveOrUpdateProduct";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<ListProducts />} />
        <Route path="/products" element={<ListProducts />} />
        <Route path="/add-product" element={<SaveOrUpdateProduct />} />
        <Route path="/edit-product/:id" element={<SaveOrUpdateProduct />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
