import React, { useEffect, useState } from 'react'
import { createEmployee, getEmployee, updateEmployee } from '../Services/EmployeeService'
import { useNavigate ,useParams} from 'react-router-dom';

const EmployeeCop = () => {
  const[firstName,setFirstName] =useState('')
  const[lastName,setLastName]=useState('')
  const[email,setemail]= useState('')
   const {id} =useParams('')
  const [errors,setError]=useState({
    firstName:'',
    lastName:'',
    email:''
  })

   const navigator=useNavigate();
   useEffect(()=>
   {
    if(id){
       getEmployee(id).then((response)=>{
        setFirstName(response.data.firstName)
        setLastName(response.data.lastName)
        setemail(response.data.email)
       }).catch(error=>
         console.error(error) 
       )
      }
   },[id])


  function saveorUpdateEmployee(e)
  { 
      
  
     e.preventDefault();

     if(validateForm()){
      const employee={firstName,lastName,email}
       console.log(employee)
       if(id){
         updateEmployee(id,employee).then((response)=>
        {
          console.log(response.data);
          navigator('/all')
        }).catch(error=>{
            console.error(error);
        })
       }
        else{

        
      
      createEmployee(employee).then((Response) =>{ 
        console.log(Response.data);
        navigator('/all')
      }).catch(error=>
      { console.error(error);

      }) 
    }
  }

  }
  function validateForm(){
     let validate=true;
      const errorsCopy= {... errors}
      if(firstName.trim())
      {
        errorsCopy.firstName='';
      }
      else{
         errorsCopy.firstName='first Name is required';
          validate=false;
      } 
      if(lastName.trim())
      {
         errorsCopy.lastName='';
      }
      else{
         errorsCopy.lastName='Last name is required';
          validate=false;
      } 
      if(email.trim())
      {
         errorsCopy.email='';
      }
      else
      {
         errorsCopy.email='email is required';
          validate =false;
      }
      setError(errorsCopy);
        return validate;
  } 
  function pageTitle()
  {
       if(id)
       {
         return <h2 className='text-center'>Update Employee</h2>
       } 
       else
       {
          return <h2 className='text-center'>Add EMployee</h2>
       }
  }

  return (
    <div className='container'>
      <br></br>
       <div className='row'>
         <div className='card col-md-6 offset-md-3 offset-md-3' >
          {pageTitle()}
           {/* <h2 className='text-center'>Add Employee</h2> */}
            <div className='card-body'>
              <form>
                <div className='form-group mb-2'>
                   <label className='form-label'>
                     First Name
                   </label>
                   <input type="text" placeholder='Enter Employee first Name' name='firstName' value={firstName} className={`form-control ${errors.firstName ? 'is-invalid':''}`}onChange={(e)=>setFirstName(e.target.value)}></input>
                 {errors.firstName&&<div className='invalid-feedback'>{ errors.firstName}</div>}
                </div>
                 <div className='form-group mb-2'>
                   <label className='form-label'>
                     Last Name
                   </label>
                   <input type="text" placeholder='Enter Employee last Name' name='LastName' value={lastName} className={`form-control ${errors.lastName ? 'is-invalid':''}`}onChange={(e)=> setLastName(e.target.value)}></input>
                    {errors.lastName&&<div className='invalid-feedback'>{ errors.lastName}</div>}
                </div>
                <div className='form-group mb-2'>
                   <label className='form-label'>
                      Email
                   </label>
                   <input type="email" placeholder='Enter Employee Email Id' name='email' value={email} className={`form-control ${errors.email? 'is-invalid':''}`}onChange={(e)=> setemail(e.target.value)}></input>
                   {errors.email &&<div className='invalid-feedback'>{errors.email}</div>}
                </div>
                <div>
                   <button className='btn btn-success' onClick={saveorUpdateEmployee}>Submit</button>
                </div>
              </form>
            </div>
         </div>
       </div>
      
    </div>
  )
}

export default EmployeeCop