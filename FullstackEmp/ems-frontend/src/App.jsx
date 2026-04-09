
import './App.css'
import EmployeeCop from './Compoments/EmployeeCop'
import { FooterCompoment } from './Compoments/FooterCompoment'
import { HeaderCompoment } from './Compoments/HeaderCompoment'
import { ListEmployComp } from './Compoments/ListEmployComp'
import { BrowserRouter,Routes,Route } from 'react-router-dom'

function App() {
    
    return(
    <>
    <BrowserRouter>
    <HeaderCompoment/>
    <Routes>
       {/* // http://localhost:3000 */}
      <Route path='/' element={<ListEmployComp/>}></Route>
        {/* //http://localhost:3000/all */}
       <Route path='/all' element={<ListEmployComp/>}></Route>
       {/* //http://localhost:3000/employee */}
       <Route path='/employee' element={<ListEmployComp/>}></Route>
       {/* //http://localhost:3000/add-employee */}
       <Route path='/add-employee' element={<EmployeeCop/>}></Route>
       {/* //http://localhost:3000/edit-employee/1 */}
       <Route path='/edit-employee/:id' element={<EmployeeCop/>}></Route>
        {/* <Route path='/delete_empl/:id' element={<EmployeeCop/>}></Route> */}
    </Routes>
     
      <FooterCompoment/>
      </BrowserRouter>
    </>
    )
}

export default App
