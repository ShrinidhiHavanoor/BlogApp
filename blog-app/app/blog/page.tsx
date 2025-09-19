import { Button } from "@/components/ui/button";
import { ArrowBigRight, Pencil, Plus, ThumbsUp, Trash } from "lucide-react";
import React from "react";
import {
  Card,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card";
import BlogForm from "@/components/blog-form";
import Link from "next/link";

interface Blog {
  id: number;
  title: string;
  description: string;
  createdAt: Date;
  updatedAt: Date;
}

const BlogPage = async () => {
  const url = "http://localhost:8080/api/v1/blogs";
  const res = await fetch(url, { cache: "no-store" });
  const blogs: Blog[] = await res.json();
  console.log(blogs);
  return (
    <div className="mt-10 flex-row w-full">
      <div className=" flex items-center justify-between w-full text-md font-semibold">
        <div>All Blogs</div>
        <div className="mr-5">
          <BlogForm />
        </div>
      </div>
      <div className="mt-4 grid grid-cols-3 gap-3">
        {blogs?.map((blog) => (
          <Card>
            <CardHeader>
              <CardTitle>{blog.title}</CardTitle>
              <CardDescription>{blog.description}</CardDescription>
            </CardHeader>
            <CardContent>
              <p>{new Date(blog.createdAt).toLocaleString()}</p>
              <p>{new Date(blog.updatedAt).toLocaleString()}</p>
            </CardContent>
            <CardFooter className="flex items-center justify-between">
              <div>
                <ThumbsUp />
              </div>
              <div className="flex items-center gap-4">
                <div>
                  <Link href={`/blog/${blog.id}`}><Pencil /></Link>
                </div>{" "}
                <div>
                  <Trash />
                </div>
              </div>
            </CardFooter>
          </Card>
        ))}
      </div>
    </div>
  );
};

export default BlogPage;
