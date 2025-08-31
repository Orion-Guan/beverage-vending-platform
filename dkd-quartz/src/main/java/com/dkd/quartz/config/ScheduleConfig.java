package com.dkd.quartz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import javax.sql.DataSource;
import java.util.Properties;

/**
 * 定时任务配置（单机部署建议删除此类和qrtz数据库表，默认走内存会最高效）
 *
 * @author ruoyi
 */
@Configuration
public class ScheduleConfig
{
    @Bean
    public SchedulerFactoryBean schedulerFactoryBean(DataSource dataSource)
    {
        SchedulerFactoryBean factory = new SchedulerFactoryBean();
        factory.setDataSource(dataSource);

        // quartz参数
        Properties prop = new Properties();
        prop.put("org.quartz.scheduler.instanceName", "RuoyiScheduler");  //同个集群下多个服务器结点的调度器名称需保持一致
        prop.put("org.quartz.scheduler.instanceId", "AUTO");   //每个服务器实例ID不可重复
        // 线程池配置（使用多线程来跑定时任务）
        prop.put("org.quartz.threadPool.class", "org.quartz.simpl.SimpleThreadPool");
        prop.put("org.quartz.threadPool.threadCount", "20");
        prop.put("org.quartz.threadPool.threadPriority", "5");
        // JobStore配置（集群模式下将jobDetail和trigger等任务信息存储在数据库中实现多服务结点共享执行任务）
        prop.put("org.quartz.jobStore.class", "org.springframework.scheduling.quartz.LocalDataSourceJobStore");
        // 集群配置
        prop.put("org.quartz.jobStore.isClustered", "true");  //开启集群模式
        prop.put("org.quartz.jobStore.clusterCheckinInterval", "15000"); //集群中各结点握手发消息检查是否存活的间隔时间
        prop.put("org.quartz.jobStore.maxMisfiresToHandleAtATime", "10"); //集群中任务错过了执行策略，各结点一次最多处理多少个任务
        prop.put("org.quartz.jobStore.txIsolationLevelSerializable", "true");  //事务隔离级别为串行化

        // sqlserver 数据库若使用的是SQLServer则取消下面注释
        // prop.put("org.quartz.jobStore.selectWithLockSQL", "SELECT * FROM {0}LOCKS UPDLOCK WHERE LOCK_NAME = ?");
        prop.put("org.quartz.jobStore.misfireThreshold", "12000"); //集群中任务执行错时重试执行策略，集群中任务执行错时重试执行策略，默认为12000毫秒，即12秒
        prop.put("org.quartz.jobStore.tablePrefix", "QRTZ_");  //数据库表前缀
        factory.setQuartzProperties(prop);

        factory.setSchedulerName("RuoyiScheduler");
        // 延时启动
        factory.setStartupDelay(1);
        factory.setApplicationContextSchedulerContextKey("applicationContextKey");
        // 可选，QuartzScheduler
        // 启动时更新己存在的Job，这样就不用每次修改targetObject后删除qrtz_job_details表对应记录了
        factory.setOverwriteExistingJobs(true);
        // 设置自动启动，默认为true
        factory.setAutoStartup(true);

        return factory;
    }
}
