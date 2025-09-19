import { CreateBlogType } from "@/components/blog-form";
import axios, { Axios, AxiosError } from "axios";
const url="http://localhost:8080/api/v1/blogs";

export const createBlog=async(createBlogObject: CreateBlogType)=>{
   try{
     const response=await axios.post(url,createBlogObject);
    if(response.status===201)return response.status; 
   }
   catch(err: unknown){
    if(axios.isAxiosError(err)){
        return err.message || err?.response?.data;
    }
    else{
        return "Unknown error Occurred";
    }
   }
    
}