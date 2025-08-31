import com.dkd.generator.util.VelocityInitializer;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.app.Velocity;

import java.io.FileWriter;
import java.io.IOException;

/**
 * @Classname Test
 * @Description
 *  一、Velocity模版引擎
 *  Velocity可以将我们后端代码动态生成的数据合并填充到事先定义好的模版文件中，然后将其填充后的模版文件输出到指定路径下的文件。
 *  步骤：
 *  1. 初始化Velocity模版引擎，用于指定其在类路径下加载模版文件。
 *  2. 创建VelocityContext实例对象，将后端代码生成的数据以键值对的形式存放到其对象中
 *  3. 使用Velocity.getTemplate方法读取模版文件并指定其文件编码格式
 *  4. 创建FileWriter文件输出流指定其渲染后的生成的文件存放位置
 *  5. 调用模版实例对象的merge方法，将上下文数据模型合并填充到模版文件中并将其填充后的文件输出到文件输出流指定的文件中。
 *
 *  二、基础语法
 *  ## ------模版注释
 *  #set($变量名 = 变量值) -----模版中定义变量
 *  $变量名 ------获取变量值
 *  ${变量名} ------获取变量值
 *  $键名.属性 -----获取上下文存储的对象属性值
 *
 * 三、条件控制语句
 * 说明: 表达式支持&&、||、！
 *  #if(表达式)
 *      值
 *  #elseif(表达式)
 *      值
 *  #else
 *      值
 *  #end
 *
 * 四、循环语句
 * #foreach($item in $变量)
 *      #foreach.index  ----元素索引
 *      #foreach.count -----元素序号
 * #end
 *
 * @Date 2025/8/23 11:41
 * @Created by Orion
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Test {

    private String name;

    private int age;

    public static void main(String[] args) throws IOException {
        //初始化velocity模版引擎，指定从类路径中下读取模版文件
        VelocityInitializer.initVelocity();

        //创建需要填充到模版中的上下文数据模型
        VelocityContext velocityContext = new VelocityContext();
        velocityContext.put("name","关山月");

        //将对象存储到上下文中
        Test object = new Test("Orion", 25);
        velocityContext.put("object",object);

        //读取模版文件
        Template template = Velocity.getTemplate("vm/test.html.vm", "UTF-8");

        //将上下文数据模型合并到模版中并输出到指定文件中
        FileWriter fileWriter = new FileWriter("E:\\Java训练营\\WorkSpaceIDEA\\dkd-parent\\dkd-generator\\src\\test\\resources\\testVelocity.html");
        template.merge(velocityContext,fileWriter);

        //释放文件字符输出流
        fileWriter.close();
    }
}
