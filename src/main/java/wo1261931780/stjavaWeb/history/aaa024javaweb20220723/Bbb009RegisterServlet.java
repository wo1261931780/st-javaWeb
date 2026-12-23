package wo1261931780.stjavaWeb.history.aaa024javaweb20220723;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * @author liujiajun_junw
 */

@WebServlet("/registerServlet")
public class Bbb009RegisterServlet extends HttpServlet {
	// private final Bbb011UserService service = new Bbb011UserService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		// 1. 获取用户名和密码数据
		// String username = request.getParameter("username");
		// String password = request.getParameter("password");

		// Bbb010User User = new Bbb010User();
		// User.setUsername(username);
		// User.setPassword(password);

		// 获取用户输入的验证码
		String checkCode = request.getParameter("checkCode");

		// 程序生成的验证码，从Session获取
		HttpSession session = request.getSession();
		String checkCodeGen = (String) session.getAttribute("checkCodeGen");

		// 比对
		if (!checkCodeGen.equalsIgnoreCase(checkCode)) {

			request.setAttribute("register_msg", "验证码错误");
			request.getRequestDispatcher("/bbb008register.jsp").forward(request, response);

			// 不允许注册
			return;
		}

		// 2. 调用service 注册
		// boolean flag = service.register(User);
		boolean flag = true;
		// 3. 判断注册成功与否
		if (flag) {
			// 注册功能，跳转登陆页面

			request.setAttribute("register_msg", "注册成功，请登录");
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		} else {
			// 注册失败，跳转到注册页面

			request.setAttribute("register_msg", "用户名已存在");
			request.getRequestDispatcher("/bbb008register.jsp").forward(request, response);
		}
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb009RegisterServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		this.doGet(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb009RegisterServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
