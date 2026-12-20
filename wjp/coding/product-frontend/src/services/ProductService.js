import axios from 'axios';

const BASE_URL = "http://localhost:8080/product";

export const getAllProducts = () => {
    return axios.get(BASE_URL);
}

export const addNewProduct = (product) => {
  return axios.post(BASE_URL, product);
};

export const getProductById = (id) => {
  return axios.get(`${BASE_URL}/${id}`);
};

export const updateProduct = (id, product) => {
  return axios.put(`${BASE_URL}/${id}`, product);
};

export const deleteProductById = (id) => {
  return axios.delete(`${BASE_URL}/${id}`);
};