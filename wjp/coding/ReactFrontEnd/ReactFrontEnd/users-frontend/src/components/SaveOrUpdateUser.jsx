import React, { useState, useEffect } from 'react';
import { updateUser, addNewUser, getUserById } from '../services/UserService';
import { useNavigate, useParams } from 'react-router-dom';

const AddUserComponent = () => {
  const [fullName, setFullName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [dob, setDob] = useState('');
  const [regAmount, setRegAmount] = useState(0);
  const [phone, setPhone] = useState('');
  const [userRole, setUserRole] = useState('');
  const navigate = useNavigate();
  const { userId } = useParams();
  const title = 'Add';
  //add new state object to hold validation errors (client side)
  const [errors, setErrors] = useState({
    
    fullName: '',
    email: '',
    password: '',
    phone: '',
    regAmount: 0,
    dob: '',
    userRole: '',
  });
  useEffect(() => {
    if (userId) {
      //make REST API call to get user details
      getUserById(userId)
        .then((response) => {
         
          setFullName(response.data.fullName);
          setEmail(response.data.email);
          setPassword(response.data.password);
          setDob(response.data.dob);
          setRegAmount(response.data.regAmount);
          setPhone(response.data.phone);
          setUserRole(response.data.userRole);
        })
        .catch((err) => {
          console.error(err);
        });
    }
  }, [userId]);
  //useEffect hook added for logging errors !
  useEffect(() => {
    console.log('Errors:', errors);
  }, [errors]);
  //add validation rules
  function validateForm() {
    //copy errors object in errorCopy
    const errorsCopy = { ...errors };
    let valid = true;
    
    if (fullName.trim()) {
      errorsCopy.fullName = '';
    } else {
      valid = false;
      errorsCopy.fullName = 'Full Name is required !';
    }
    setErrors(errorsCopy);
    return valid;
  }
  function createNewUser() {
    //create user object
    const user = {
      
      fullName,
      email,
      password,
      dob,
      regAmount,
      phone,
      userRole,
    };
    console.log(user);
    addNewUser(user)
      .then((response) => {
        console.log(response.data);
        navigate('/users');
      })
      .catch((err) => {
        console.error(err);
      });
  }
  function updateUserDetails() {
    //create user object
    const user = {
      fullName,
      email,
      password,
      dob,
      regAmount,
      phone,
      userRole,
    };
    console.log('update ' + user);
    updateUser(userId, user)
      .then((response) => {
        console.log(response.data);
        navigate('/users');
      })
      .catch((err) => {
        console.error(err);
      });
  }
  //JS function to save user details
  /*
  1. create user object from the state
  2. invoke UserService's addUser n pass this 
  3. navigate to list users
  */
  function saveOrUpdateUserDetails(e) {
    e.preventDefault();
    //check for validation errors
    if (validateForm()) {
      if (userId) {
        //update user
        updateUserDetails();
      } else {
        createNewUser();
      }
    } else {
      console.error(`validation errors ${errors}`);
    }
  }
  return (
    <div className='container'>
      <div className='row justify-content-center'>
        <div className='col-md-6'>
          <div className='card'>
            <h3 className='card-header'>
              {userId ? 'Update' : 'Add'} User Details
            </h3>
            <div className='card-body'>
              <form>
                <div className='form-row mb-3'>
                  <label className='col-form-label'>Full Name</label>
                  <input
                    type='text'
                    className={`form-control ${
                      errors.fullName ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter User Full Name'
                    name='fullName'
                    value={fullName}
                    onChange={(e) => setFullName(e.target.value)}
                  />
                  {errors.fullName && (
                    <div className='invalid-feedback'>{errors.fullName}</div>
                  )}
                </div>
                
                <div className='mb-3'>
                  <label className='form-label'>Email</label>
                  <input
                    type='email'
                    className={`form-control ${
                      errors.email ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter User Email'
                    name='email'
                    value={email}
                    onChange={(e) => setEmail(e.target.value)}
                  />
                  {errors.email && (
                    <div className='invalid-feedback'>{errors.email}</div>
                  )}
                </div>
                <div className='mb-3'>
                  <label className='form-label'>Password</label>
                  <input
                    type='password'
                    className={`form-control ${
                      errors.description ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter User Password'
                    name='password'
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                  />
                  {errors.password && (
                    <div className='invalid-feedback'>{errors.password}</div>
                  )}
                </div>
                <div className='mb-3'>
                  <label className='form-label'>DoB</label>
                  <input
                    type='date'
                    className={`form-control ${errors.dob ? 'is-invalid' : ''}`}
                    placeholder='Enter User DoB'
                    name='dob'
                    value={dob}
                    onChange={(e) => setDob(e.target.value)}
                  />
                  {errors.dob && (
                    <div className='invalid-feedback'>{errors.dob}</div>
                  )}
                </div>
                <div className='mb-3'>
                  <label className='form-label'>Reg Amount</label>
                  <input
                    type='number'
                    className={`form-control ${
                      errors.regAmount ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter Reg Amount'
                    name='regAmount'
                    value={regAmount}
                    onChange={(e) => setRegAmount(e.target.value)}
                  />
                  {errors.regAmount && (
                    <div className='invalid-feedback'>{errors.regAmount}</div>
                  )}
                </div>
                <div className='mb-3'>
                  <label className='form-label'>Phone</label>
                  <input
                    type='text'
                    className={`form-control ${
                      errors.phone ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter User Phone'
                    name='phone'
                    value={phone}
                    onChange={(e) => setPhone(e.target.value)}
                  />
                  {errors.phone && (
                    <div className='invalid-feedback'>{errors.phone}</div>
                  )}
                </div>
                <div className='mb-3'>
                  <label className='form-label'>User Role</label>
                  <input
                    type='text'
                    className={`form-control ${
                      errors.userRole ? 'is-invalid' : ''
                    }`}
                    placeholder='Enter User Role'
                    name='userRole'
                    value={userRole}
                    onChange={(e) => setUserRole(e.target.value)}
                  />
                  {errors.userRole && (
                    <div className='invalid-feedback'>{errors.userRole}</div>
                  )}
                </div>
                <div className='d-grid gap-2'>
                  <button
                    className='btn btn-success'
                    onClick={saveOrUpdateUserDetails}
                  >
                    Submit
                  </button>
                </div>
              </form>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default AddUserComponent;
