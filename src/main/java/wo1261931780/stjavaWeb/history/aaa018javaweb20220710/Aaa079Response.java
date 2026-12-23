package wo1261931780.stjavaWeb.history.aaa018javaweb20220710;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static wo1261931780.stjavaWeb.history.aaa002jdbc20220531.Aaa001Demo.LOG_SHOW;

/**
 * Created by Intellij IDEA.
 * Project:show
 * Package:demo
 *
 * @param
 * @author liujiajun_junw
 * @Date 2022-07-21-19  星期日
 * @description
 * @return
 * @exception
 */
@WebServlet("/Aaa079Response")
public class Aaa079Response extends HttpServlet {
	/**
	 * @param req
	 * @param resp
	 * @throws ServletException
	 * @throws IOException
	 */
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {

		// super.doGet(req, resp);
		LOG_SHOW.debug("我被重定向了");
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Aaa079Response.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	/**
	 * @param req
	 * @param resp
	 * @throws ServletException
	 * @throws IOException
	 */
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {

		// super.doPost(req, resp);
		this.doGet(req, resp);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Aaa079Response.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
