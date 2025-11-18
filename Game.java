import javax.swing.*;

public class Game extends JFrame {//继承界面对象
    //游戏主界面
    public Game(){//构造方法
        //初始化界面
        initJFrame();

        //初始化菜单
        initJMenu();

        //初始化图片
        initImage();

        //让界面显示出来(建议放最后)
        this.setVisible(true);
    }



    //初始化图片
    private void initImage() {
        //创建一个图片ImageIcon的对象
        ImageIcon a = new ImageIcon("D:\\.java\\代码\\code\\PuzzleGame\\18_135842_853.png");
        //创建JLabel的对象(管理容器)
        JLabel b= new JLabel(a);
        //把管理容器添加到界面中
        this.add(b);
    }






    //初始化界面
    private void initJFrame(){
        //设置界面宽高
        this.setSize(603,680);
        //设置界面标题
        this.setTitle("拼图单机版 v1.0");
        //设置界面置顶
        this.setAlwaysOnTop(true);
        //设置界面居中
        this.setLocationRelativeTo(null);
        //设置关闭模式
        this.setDefaultCloseOperation(3);
    }







    //初始化菜单
    private void initJMenu(){
        //初始化菜单
        JMenuBar jMenuBar = new JMenuBar();
        //创建菜单
        JMenu functionJMenu = new JMenu("功能");
        JMenu aboutJMenu = new JMenu("关于我们");
        //创建选项下面的条目对象
        JMenuItem replayItem = new JMenuItem("重新游戏");
        JMenuItem reLoginItem = new JMenuItem("重新登录");
        JMenuItem exit = new JMenuItem("关闭游戏");
        JMenuItem accountItem = new JMenuItem("公众号");

        //将每个选项下面的条目添加到选项中
        functionJMenu.add(replayItem);
        functionJMenu.add(reLoginItem);
        functionJMenu.add(exit);

        aboutJMenu.add(accountItem);

        //将两个选项添加到菜单
        jMenuBar.add(functionJMenu);
        jMenuBar.add(aboutJMenu);

        //给整个界面设置菜单
        this.setJMenuBar(jMenuBar);
    }
}
