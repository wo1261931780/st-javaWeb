package wo1261931780.stjavaWeb.history.aaa025javaweb20220724;


import com.alibaba.fastjson2.JSON;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import static wo1261931780.stjavaWeb.history.aaa002jdbc20220531.Aaa001Demo.LOG_SHOW;

/**
 * Created by Intellij IDEA.
 * Project:ajax-demo
 * Package:${PACKAGE_NAME}
 *
 * @param
 * @author liujiajun_junw
 * @Date 2022-07-11-11  星期日
 * @description
 * @return
 * @exception
 */


@WebServlet(name = "Bbb014Servlet", value = "/Bbb014Servlet")
public class Bbb014Servlet extends HttpServlet {

	private final Bbb013Service result = new Bbb013Service();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		request.setCharacterEncoding("UTF-8");
		List<Bbb015brandPojo> bbb015BrandPojos = result.selectAll();
		// 将java对象转化为json字符串，成为序列化
		// 将字符串转换为java对象，反序列化
		String s = JSON.toJSONString(bbb015BrandPojos);
		LOG_SHOW.debug("我是结果：" + s);
		response.setContentType("text/json;charset=utf-8");
		response.getWriter().write(s);
		request.getParameter("name");// 这里是不能直接拿到json数据的
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb014Servlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {

		this.doGet(request, response);
	
		} catch (Exception e) {
			java.util.logging.Logger.getLogger(Bbb014Servlet.class.getName()).log(java.util.logging.Level.WARNING, "Servlet execution failed", e);
		}
	}
}
