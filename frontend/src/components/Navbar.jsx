import React, { useState } from "react"
import {Menu,X  } from "lucide-react"
import { Link } from "react-router-dom";

const Navbar = ()=>{
    const [isOpen , SetIsOpen] = useState(false);

    const navLinks = [
        {name: "Home" , path: "/"},
        {name: "About" , path: "/about"},
        {name: "Contact" , path: "/contact"},
    ]
    const navLinksLogin = [
        {name: "Home" , path: "/"},
        {name: "Profile" , path: "/profile"},
        {name: "Upload" , path: "/upload"},
    ]

    return(
        <>
            <div className="rounded-2xl border-1 border-white px-4 mt-2 mx-4 py-2 flex justify-between items-center cursor-pointer">
                <div>
                    <h1 className="text-2xl font-semibold">UPLOAD.COM</h1>
                </div>

                <div className="md:flex hidden">
                    <ul className="flex justify-between items-center gap-8">
                        {navLinks.map((item)=>(
                           <li key={item.path}>
                            <Link to={item.path} >{item.name} </Link>
                           </li>
                                
                                
                            
                        ))}
                    </ul>
                </div>
                <div className="hidden md:flex">
                    <button  className="cursor-pointer border-2 border-white rounded-xl px-6 py-2 ">Register</button>
                </div>

                <div className="md:hidden" onClick={()=>SetIsOpen(!isOpen)}>
                    {isOpen ? <X/> : <Menu/>}
                    
                </div>

                

            </div>

            {isOpen && (
                    <ul className="md:hidden mt-4 flex flex-col gap-8 items-center  h-full w-full bg-black" onClick={()=> SetIsOpen(!isOpen)}>
                        {navLinks.map((item)=>(
                            <li key={item.path}>
                            <Link to={item.path} >{item.name} </Link>
                           </li>
                        ))}
                         <button  className="cursor-pointer border-2 border-white rounded-xl px-6 py-2 ">Register</button>
                    </ul>
                )}
        </>
    )
}

export default Navbar;