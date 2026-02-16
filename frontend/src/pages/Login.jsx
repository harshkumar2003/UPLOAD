import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { loginUser } from "../service/authService";

const Login = ()=>{
    const [email,setEmail] = useState("");
    const [password,setPassword] = useState("");
    const[loading,setLoading] = useState(false);
    const [error, setError] = useState("");

    const navigate = useNavigate();

    const handleLogin = async(e)=>{
        e.preventDefault();
        setLoading(true);
        setError("");

        try
        {
            await loginUser({email,password});
            navigate("/dashboard")
        }
        catch(err)
        {
            setError("Invalid credentials");
        }
        finally
        {
            setLoading(false);
        }
    }






    return(    
            <div className=" flex justify-center mt-20 mb-20">
                <div className="border-2 border-white w-100 h-100 rounded-2xl ">
                    <form action="" className="px-4 py-4 pt-10 " onSubmit={handleLogin}>
                        <div className="flex flex-col gap-2">
                            <label htmlFor="">Email</label>
                            <input value={email} onChange={(e)=>setEmail(e.target.value)} id="email" type="email" placeholder="Enter Your Email" className="placeholder:px-4 py-2 rounded-xl border-1 border-white focus:outline-none focus:px-1 focus:border-orange-500 focus:ring-2 focus:ring-orange-500/40 transition duration-300 "/>
                        </div>
                        <div className="flex flex-col gap-2 mt-10">
                            <label htmlFor="">Password</label>
                            <input value={password} onChange={(e)=>setPassword(e.target.value)} id="password" type="password" placeholder="Enter Your Password" className="placeholder:px-4 py-2 rounded-xl border-1 border-white focus:outline-none focus:px-1 focus:border-orange-500 focus:ring-2 focus:ring-orange-500/40 transition duration-300"/>
                        </div>

                        <div className="mt-10 flex justify-center items-center">
                            <button type="submit" className="border border-none  bg-orange-500 px-10 py-2 rounded-xl items-center text-white text-xl cursor-pointer" >Login</button>
                        </div>
                        {error && <p>{error}</p>}
                    </form>
                </div>

            </div>
        

    )
}
export default Login;