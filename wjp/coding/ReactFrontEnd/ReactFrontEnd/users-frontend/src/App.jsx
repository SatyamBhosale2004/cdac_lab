import './App.css';
import SaveOrUpdateUserComponent from './components/SaveOrUpdateUser';
import FooterComponent from './components/FooterComponent';
import HeaderComponent from './components/HeaderComponent';
import ListUsers from './components/ListUsers';
import { BrowserRouter, Routes, Route } from 'react-router-dom';

function App() {
  return (
    <div>
      <BrowserRouter>
        <HeaderComponent />
        <Routes>
          {/* http://localhost:3000 */}
          <Route path='/' element={<ListUsers />} />
          {/* http://localhost:3000/users */}
          <Route path='/users' element={<ListUsers />} />
          {/* http://localhost:3000/add-user */}
          <Route path='/add-user' element={<SaveOrUpdateUserComponent />} />
          {/* http://localhost:3000/edit-user/userId */}
          <Route
            path='/edit-user/:userId'
            element={<SaveOrUpdateUserComponent />}
          />
        </Routes>
        {/* <FooterComponent /> */}
      </BrowserRouter>
    </div>
  );
}

export default App;
