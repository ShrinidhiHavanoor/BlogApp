"use client";
import { useParams } from "next/navigation";

import { z } from "zod";

const formSchema = z.object({
  username: z.string().min(2).max(50),
});
interface EditPageProps {
  params: { blogId: string };
}

const EditPage = () => {
  const params: { blogId: string } = useParams();
  return <div>EditPage{params.blogId}</div>;
};

export default EditPage;
