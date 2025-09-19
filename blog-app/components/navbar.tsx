import Links from "@/lib/links";
import { Box } from "lucide-react";
import Link from "next/link";
import React from "react";

const Navbar = ({ links }: { links: { label: string; href: string }[] }) => {
  return (
    <div className="w-full h-16 border-b-2 shadow-sm text-black flex items-center justify-between px-4">
      <Link href={"/"}>
        <div className="flex gap-1 text-xl items-center">
          Blog-App
          <Box className="size-5" />
        </div>
      </Link>
      <div className="flex gap-4 mr-10">
        {links.map((link) => (
          <Link href={link.href}>{link.label}</Link>
        ))}
      </div>
    </div>
  );
};

export default Navbar;
