package p1;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/add")
@SuppressWarnings("serial")
public class AddProductServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,HttpServletResponse res)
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
			ProductBean pb=new ProductBean();
			pb.setCode(req.getParameter("code"));
			pb.setName(req.getParameter("name"));
			pb.setPrice(Float.parseFloat(req.getParameter("price")));
			pb.setQty(Integer.parseInt(req.getParameter("qty")));
			int k=new ProductDAO().add(pb);
		pw.println("Page belongs to"+ab.getfName()+"<br>");
		RequestDispatcher rd=
		req.getRequestDispatcher("link1.html");
		rd.include(req, res);
		if(k>0) {
		pw.println("<br>Product added Successfully");
		}
		}
		}
	}


