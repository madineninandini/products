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
@WebServlet("/update")
@SuppressWarnings("serial")

public class UpdateProductServlet extends HttpServlet{
	protected void doPost(HttpServletRequest req,
			HttpServletResponse res)throws ServletException,
			IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			HttpSession hs=req.getSession(false);
			if(hs==null) {
			pw.println("invalid username or password<br>");
			RequestDispatcher rd=
			req.getRequestDispatcher("home.html");
			rd.include(req, res);
			}else {
			AdminBean ab=(AdminBean)hs.getAttribute("ab");
			pw.println("Page belongs to"+ab.getfName());
			//ArrayList<ProductBean> al= new ArrayList<>();
			    //  hs.getAttribute("al");
			ArrayList<ProductBean>al=
			(ArrayList<ProductBean>)hs.getAttribute("al");
			String code=req.getParameter("pcode");
			al.forEach((k)->
			{
			if(code.equals(k.getCode())) {
				k.setPrice(Float.parseFloat(req.getParameter("pprice")));
				k.setQty(Integer.parseInt(req.getParameter("pqty")));
				int z=new UpdateProductDAO().update(k);
				if(z>0) {
				pw.println("Product updated Successfully..<br>");
				}
				}
				});
				RequestDispatcher rd=
				req.getRequestDispatcher("link1.html");
				rd.include(req,res);
				}
				}
			}


