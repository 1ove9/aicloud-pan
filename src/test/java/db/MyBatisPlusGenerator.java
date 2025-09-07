package db;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.TemplateType;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import org.apache.ibatis.type.JdbcType;

import java.util.Collections;

public class MyBatisPlusGenerator {
    public static void main(String[] args) {
        String userName = "root";
        String password = "Woshitiancai.";
        String serverInfo = "120.26.82.170:3306";
        String targetModuleNamePath = "/";
        String dbName = "dcloud_aipan";
        String[] tables = {
                "account", "file", "account_file", "file_chunk",
                "file_suffix", "file_type", "share", "share_file", "storage"
        };

        // 使用 FastAutoGenerator 快速配置代码生成器
        FastAutoGenerator.create(
                        "jdbc:mysql://" + serverInfo + "/" + dbName
                                + "?useUnicode=true&characterEncoding=utf-8&useSSL=false"
                                + "&serverTimezone=Asia/Shanghai&tinyInt1isBit=true",
                        userName, password)
                .globalConfig(builder -> {
                    builder.author("cloudy") // 设置作者
                            .commentDate("yyyy-MM-dd")
                            .enableSpringdoc()
                            .disableOpenDir() // 禁止打开输出目录
                            .dateType(DateType.ONLY_DATE) // 定义生成的实体类中日期类型
                            .outputDir(System.getProperty("user.dir") + targetModuleNamePath + "/src/main/java"); // 指定输出目录
                })
                .packageConfig(builder -> {
                    builder.parent("net.xdclass") // 父包模块名
                            .entity("model") // Entity 包名 默认值: entity
                            .mapper("mapper") // Mapper 包名 默认值: mapper
                            .pathInfo(Collections.singletonMap(
                                    OutputFile.xml,
                                    System.getProperty("user.dir") + targetModuleNamePath + "/src/main/resources/mapper"
                            ));
                })
                .dataSourceConfig(builder -> {
                    // Mysql 下 tinyint 字段转换
                    builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                        if (JdbcType.TINYINT == metaInfo.getJdbcType()) {
                            return DbColumnType.BOOLEAN;
                        }
                        return typeRegistry.getColumnType(metaInfo);
                    });
                })
                .strategyConfig(builder -> {
                    builder.addInclude(tables) // 设置需要生成的表名
                            .entityBuilder() // Entity 策略配置
                            .enableFileOverride() // 开启生成 Entity 层文件覆盖
                            .idType(IdType.ASSIGN_ID) // 主键策略 雪花算法自动生成的id
                            .enableLombok() // 开启 lombok
                            .logicDeleteColumnName("del") // 逻辑删除字段
                            .enableTableFieldAnnotation() // 属性加上注解说明
                            .formatFileName("%sDO") // 格式化生成的文件名称
                            .controllerBuilder().disable() // 不生成 Controller
                            .serviceBuilder().disable() // 不生成 Service
                            .mapperBuilder() // Mapper 策略配置
                            .enableFileOverride() // 覆盖已有 Mapper 文件
                            .formatMapperFileName("%sMapper") // Mapper 命名
                            .superClass(BaseMapper.class) // 继承的父类
                            .enableBaseResultMap() // 开启生成 resultMap
                            .enableBaseColumnList() // 开启生成 SQL 片段
                            .formatXmlFileName("%sMapper"); // 格式化 xml 文件名称
                })
                .templateConfig(builder -> {
                    // 不生成 Controller 和 Service
                    builder.disable(TemplateType.CONTROLLER, TemplateType.SERVICE, TemplateType.SERVICE_IMPL);
                })
                .execute(); // 执行生成
    }
}
