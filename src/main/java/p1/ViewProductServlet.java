package p1;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/view")
@SuppressWarnings("serial")
public class ViewProductServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req,HttpServletResponse res)
			throws ServletException,IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			HttpSession hs=req.getSession(false);
			if(hs==null) {
			pw.println("Invalid Login Details");
			RequestDispatcher rd=
			req.getRequestDispatcher("home.html");
			rd.include(req, res);
			}else {
			AdminBean ab=(AdminBean)hs.getAttribute("ab");
			pw.println("Page Belongs to"+ab.getfName()+"<br>");
			ArrayList<ProductBean>al=new ViewProductsDAO().retrieve();
			hs.setAttribute("al", al);
			if(al.size()==0) {
			pw.println("No Product Avialable...<br>");
			}else {
			al.forEach((k)->{
			ProductBean pb=(ProductBean)k;
			pw.println(pb.getCode()+"&nbsp&nbsp&nbsp"
			+pb.getName()+"&nbsp&nbsp&nbsp"
			+pb.getPrice()+"&nbsp&nbsp&nbsp"
			+pb.getQty()+"&nbsp&nbsp&nbsp"+"<a href='edit?pcode="+pb.getCode()+"'>Edit</a><br>");
			});
			pw.println("<a href='link1.html'>Back</a>"
			+"&nbsp&nbsp&nbsp&nbsp"
			+"<a href='logout'>Logout</a>");

			}
			} 
			}

}
