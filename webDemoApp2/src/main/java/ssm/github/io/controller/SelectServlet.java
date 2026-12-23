package ssm.github.io.controller; /**
 * Created by Intellij IDEA.
 * Project:st-ssm.github.io
 * Package:${PACKAGE_NAME}
 *
 * @author liujiajun_junw
 * @Date 2022-07-21-38  星期六
 * @description
 * @param
 * @return
 * @exception
 */

import ssm.github.io.pojo.TbBrand;
import ssm.github.io.service.DemoService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "SelectServlet", value = "/SelectServlet")
public class SelectServlet extends HttpServlet {
	private final DemoService demoService = new DemoService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		// request.setCharacterEncoding("UTF-8");

		List<TbBrand> tbBrands = demoService.selectAll();
		request.setAttribute("brand", tbBrands);
		request.getRequestDispatcher("/showMeTable.jsp").forward(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(SelectServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		this.doGet(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(SelectServlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
