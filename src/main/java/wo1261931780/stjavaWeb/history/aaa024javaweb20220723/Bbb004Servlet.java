package wo1261931780.stjavaWeb.history.aaa024javaweb20220723;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Created by Intellij IDEA.
 * Project:ajax-demo
 * Package:${PACKAGE_NAME}
 *
 * @param
 * @author liujiajun_junw
 * @Date 2022-07-21-36  星期六
 * @description
 * @return
 * @exception
 */

@WebServlet(name = "Bbb014Servlet", value = "/Bbb014Servlet")
public class Bbb004Servlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		request.setCharacterEncoding("UTF-8");
		// String name = request.getParameter("name");

		boolean result = true;
		response.getWriter().write("我是结果：" + result);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb004Servlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		this.doGet(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb004Servlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
