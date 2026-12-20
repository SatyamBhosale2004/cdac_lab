import { useEffect, useState } from 'react';
import { deleteUserById, getAllUsers } from '../services/UserService';
import { useNavigate } from 'react-router-dom';
const ListUsers = () => {
  const [users, setUsers] = useState([]);
  const navigate = useNavigate();
  //useEffect hook
  useEffect(() => {
    getUsers();
  }, []);
  //function  to get all user details from the backend
  function getUsers() {
    getAllUsers()
      .then((response) => {
        setUsers(response.data);
      })
      .catch((error) => {
        console.error(error);
      });
  }
  //function to navigate user to add new user component
  function addNewUser() {
    navigate('/add-user');
  }
  //function for update btn click handler
  function handleUpdateUser(userId) {
    console.log('in update ' + userId);
    //navigate to SaveOrUpdateUpdateUser
    navigate(`/edit-user/${userId}`);
  }
  function handleDeleteUser(userId) {
    //REST API call
    deleteUserById(userId)
      .then((response) => {
        console.log(response.data);
        // navigate('/users');
        getUsers();
      })
      .catch((err) => console.error(err));
  }
  return (
    <div className='container'>
      <button className='btn btn-primary mb-2 mt-2' onClick={addNewUser}>
        Add New User
      </button>
      {users && (
        <div>
          <h3>User List</h3>
          <table className='table table-striped table-bordered'>
            <thead>
              <tr>
                <td>User ID</td>
                <td>Name</td>
                <td>Email</td>
                <td>Phone</td>
                <td>Dob</td>
                <td>Reg Amount</td>
                <td>Last Updated</td>
                <td>Actions</td>
                <td>Actions</td>
              </tr>
            </thead>
            <tbody>
              {users.map((user) => (
                <tr key={user.userId}>
                  <td>{user.userId}</td>
                  <td>
                    {user.fullName}
                  </td>
                  <td>{user.email}</td>
                  <td>{user.phone}</td>
                  <td>{user.dob}</td>
                  <td>{user.regAmount}</td>
                  <td>{user.lastUpdated}</td>

                  <td>
                    <button
                      className='btn btn-info'
                      onClick={() => handleUpdateUser(user.userId)}
                    >
                      Update
                    </button>
                  </td>
                  <td>
                    <button
                      className='btn btn-danger'
                      onClick={() => handleDeleteUser(user.userId)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
};
export default ListUsers;
