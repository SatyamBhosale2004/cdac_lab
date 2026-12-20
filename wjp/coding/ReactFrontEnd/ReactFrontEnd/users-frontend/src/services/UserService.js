import axios from 'axios';
const BASE_URL = 'http://localhost:8080/users';
export const getAllUsers = () => {
  return axios.get(BASE_URL);
};

export const addNewUser = (user) => {
  return axios.post(BASE_URL, user);
};
export const getUserById = (id) => {
  return axios.get(BASE_URL + `/${id}`);
};
export const updateUser = (id, user) => {
  return axios.put(BASE_URL + `/${id}`, user);
};
export const deleteUserById = (id) => {
  return axios.delete(BASE_URL + `/${id}`);
};
