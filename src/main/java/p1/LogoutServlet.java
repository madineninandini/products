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
@WebServlet("/logout")
@SuppressWarnings("serial")

public class LogoutServlet extends HttpServlet{
	protected void doGet(HttpServletRequest req,
			HttpServletResponse res)throws ServletException,
			IOException{
			PrintWriter pw=res.getWriter();
			res.setContentType("text/html");
			HttpSession hs=req.getSession(false);
			if(hs==null) {
				pw.println("invalid username or password<br>");
				}else {
				hs.removeAttribute("ab");
				hs.invalidate();
				pw.println("logged out successfully");
				}
				RequestDispatcher rd=
				req.getRequestDispatcher("home.html");
				rd.include(req, res);
				}
				}


