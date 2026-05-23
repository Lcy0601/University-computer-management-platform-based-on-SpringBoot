-- MySQL dump 10.13  Distrib 5.7.31, for Linux (x86_64)
--
-- Host: localhost    Database: shiyanshi88x6c3gh
-- ------------------------------------------------------
-- Server version	5.7.31

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Current Database: `shiyanshi88x6c3gh`
--

/*!40000 DROP DATABASE IF EXISTS `shiyanshi88x6c3gh`*/;

CREATE DATABASE /*!32312 IF NOT EXISTS*/ `shiyanshi88x6c3gh` /*!40100 DEFAULT CHARACTER SET utf8mb4 */;

USE `shiyanshi88x6c3gh`;

--
-- Table structure for table `canceldevicereservation`
--

DROP TABLE IF EXISTS `canceldevicereservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `canceldevicereservation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `quantity` int(11) DEFAULT NULL COMMENT '借用数量',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `borrowtime` datetime DEFAULT NULL COMMENT '借用时间',
  `studentid` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `cancelthedescription` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消说明',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `reservationnumber` (`reservationnumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='取消设备预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `canceldevicereservation`
--

LOCK TABLES `canceldevicereservation` WRITE;
/*!40000 ALTER TABLE `canceldevicereservation` DISABLE KEYS */;
INSERT INTO `canceldevicereservation` VALUES (1,'2026-05-16 08:24:49','1111111111','EQ020','激光粒度仪','颗粒分析设备','护理学院',24,'upload/canceldevicereservation_实验室常见伤害分级急救处理流程1.jpg,upload/canceldevicereservation_实验室常见伤害分级急救处理流程2.jpg,upload/canceldevicereservation_实验室常见伤害分级急救处理流程3.jpg','Mastersizer3000','2026-05-16 16:24:49','001','吴磊','13467890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','是',''),(2,'2026-05-16 08:24:49','2222222222','EQ011','磁力搅拌器','搅拌设备','音乐学院',44,'upload/canceldevicereservation_实验室火灾报警疏散与救援预案1.jpg,upload/canceldevicereservation_实验室火灾报警疏散与救援预案2.jpg,upload/canceldevicereservation_实验室火灾报警疏散与救援预案3.jpg','RHbasic','2026-05-16 16:24:49','005','胡宇','13456789012','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','是',''),(3,'2026-05-16 08:24:49','3333333333','EQ007','高速离心机','分离设备','艺术学院',68,'upload/canceldevicereservation_高压仪器气密性检查与泄压流程1.jpg,upload/canceldevicereservation_高压仪器气密性检查与泄压流程2.jpg,upload/canceldevicereservation_高压仪器气密性检查与泄压流程3.jpg','H1650-W','2026-05-16 16:24:49','006','林小雨','13556789012','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','是',''),(4,'2026-05-16 08:24:49','4444444444','EQ010','pH计','分析仪器','美术学院',55,'upload/canceldevicereservation_精密仪器防尘防潮与定期校准要求1.jpg,upload/canceldevicereservation_精密仪器防尘防潮与定期校准要求2.jpg,upload/canceldevicereservation_精密仪器防尘防潮与定期校准要求3.jpg','HQ40d','2026-05-16 16:24:49','003','王强','13490123456','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','是',''),(5,'2026-05-16 08:24:49','5555555555','EQ008','生物安全柜','防护设备','历史学院',72,'upload/canceldevicereservation_电气火灾灭火器材选择与断电操作1.jpg,upload/canceldevicereservation_电气火灾灭火器材选择与断电操作2.jpg,upload/canceldevicereservation_电气火灾灭火器材选择与断电操作3.jpg','A2-4B1','2026-05-16 16:24:49','002','杨洁','13590123456','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','是',''),(6,'2026-05-16 08:24:49','6666666666','EQ006','恒温培养箱','温控设备','新闻与传播学院',58,'upload/canceldevicereservation_电气设备接地电阻检测与绝缘防护1.jpg,upload/canceldevicereservation_电气设备接地电阻检测与绝缘防护2.jpg,upload/canceldevicereservation_电气设备接地电阻检测与绝缘防护3.jpg','DHP-9052','2026-05-16 16:24:49','004','张嘉怡','13589012345','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','是',''),(7,'2026-05-16 08:24:49','7777777777','EQ014','酶标仪','免疫检测设备','教育学院',92,'upload/canceldevicereservation_化学品泄漏分级应急处置方法1.jpg,upload/canceldevicereservation_化学品泄漏分级应急处置方法2.jpg,upload/canceldevicereservation_化学品泄漏分级应急处置方法3.jpg','RT-6100','2026-05-16 16:24:49','007','郑晓琳','13501234567','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','是',''),(8,'2026-05-16 08:24:49','8888888888','EQ015','旋转蒸发仪','分离设备','管理学院',46,'upload/canceldevicereservation_实验室危险化学品废弃物处置规范1.jpg,upload/canceldevicereservation_实验室危险化学品废弃物处置规范2.jpg,upload/canceldevicereservation_实验室危险化学品废弃物处置规范3.jpg','RE-52AA','2026-05-16 16:24:49','008','高雪','13489012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','是','');
/*!40000 ALTER TABLE `canceldevicereservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cancellaboratoryreservation`
--

DROP TABLE IF EXISTS `cancellaboratoryreservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `cancellaboratoryreservation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `appointmentdate` date DEFAULT NULL COMMENT '预约日期',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `canceltime` datetime DEFAULT NULL COMMENT '取消时间',
  `cancelremarks` longtext COLLATE utf8mb4_unicode_ci COMMENT '取消备注',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='取消实验室预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cancellaboratoryreservation`
--

LOCK TABLES `cancellaboratoryreservation` WRITE;
/*!40000 ALTER TABLE `cancellaboratoryreservation` DISABLE KEYS */;
INSERT INTO `cancellaboratoryreservation` VALUES (1,'2026-05-16 08:24:49','4002','预约编号1','航空实验室','应用研究','upload/cancellaboratoryreservation_航空实验室1.jpg,upload/cancellaboratoryreservation_航空实验室2.jpg,upload/cancellaboratoryreservation_航空实验室3.jpg','护理学院','航空楼5层','001','吴磊','15267890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-05-16','时间段1','2026-05-16 16:24:49','取消备注1','是',''),(2,'2026-05-16 08:24:49','4004','预约编号2','光学实验室','应用研究','upload/cancellaboratoryreservation_光学实验室1.jpg,upload/cancellaboratoryreservation_光学实验室2.jpg,upload/cancellaboratoryreservation_光学实验室3.jpg','音乐学院','光学楼3层','005','胡宇','13987654321','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','2026-05-16','时间段2','2026-05-16 16:24:49','取消备注2','是',''),(3,'2026-05-16 08:24:49','4001','预约编号3','材料测试室','应用研究','upload/cancellaboratoryreservation_材料测试室1.jpg,upload/cancellaboratoryreservation_材料测试室2.jpg,upload/cancellaboratoryreservation_材料测试室3.jpg','艺术学院','工程楼2层','006','林小雨','15178901234','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-05-16','时间段3','2026-05-16 16:24:49','取消备注3','是',''),(4,'2026-05-16 08:24:49','4008','预约编号4','医学影像室','应用研究','upload/cancellaboratoryreservation_医学影像室1.jpg,upload/cancellaboratoryreservation_医学影像室2.jpg,upload/cancellaboratoryreservation_医学影像室3.jpg','美术学院','科研楼4层','003','王强','13678901234','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-05-16','时间段4','2026-05-16 16:24:49','取消备注4','是',''),(5,'2026-05-16 08:24:49','4005','预约编号5','能源实验室','基础研究','upload/cancellaboratoryreservation_能源实验室1.jpg,upload/cancellaboratoryreservation_能源实验室2.jpg,upload/cancellaboratoryreservation_能源实验室3.jpg','历史学院','能源楼3层','002','杨洁','13276543210','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-05-16','时间段5','2026-05-16 16:24:49','取消备注5','是',''),(6,'2026-05-16 08:24:49','4003','预约编号6','力学实验室','应用研究','upload/cancellaboratoryreservation_力学实验室1.jpg,upload/cancellaboratoryreservation_力学实验室2.jpg,upload/cancellaboratoryreservation_力学实验室3.jpg','新闻与传播学院','机械楼3层','004','张嘉怡','13290123456','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-05-16','时间段6','2026-05-16 16:24:49','取消备注6','是',''),(7,'2026-05-16 08:24:49','4006','预约编号7','电子测试室','检测服务','upload/cancellaboratoryreservation_电子测试室1.jpg,upload/cancellaboratoryreservation_电子测试室2.jpg,upload/cancellaboratoryreservation_电子测试室3.jpg','教育学院','电信楼5层','007','郑晓琳','13890123456','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','2026-05-16','时间段7','2026-05-16 16:24:49','取消备注7','是',''),(8,'2026-05-16 08:24:49','4007','预约编号8','微生物室','应用研究','upload/cancellaboratoryreservation_微生物室1.jpg,upload/cancellaboratoryreservation_微生物室2.jpg,upload/cancellaboratoryreservation_微生物室3.jpg','管理学院','生物楼1层','008','高雪','13189012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-05-16','时间段8','2026-05-16 16:24:49','取消备注8','是','');
/*!40000 ALTER TABLE `cancellaboratoryreservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chat`
--

DROP TABLE IF EXISTS `chat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chat` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `adminid` bigint(20) DEFAULT NULL COMMENT '管理员id',
  `ask` longtext COLLATE utf8mb4_unicode_ci COMMENT '提问',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复',
  `isreply` int(11) DEFAULT NULL COMMENT '是否回复',
  `isread` int(11) DEFAULT '0' COMMENT '已读/未读(1:已读,0:未读)',
  `uname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `uimage` longtext COLLATE utf8mb4_unicode_ci COMMENT '用户头像',
  `type` int(11) DEFAULT '1' COMMENT '内容类型(1:文本,2:图片,3:视频,4:文件,5:表情)',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='智能问答';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chat`
--

LOCK TABLES `chat` WRITE;
/*!40000 ALTER TABLE `chat` DISABLE KEYS */;
INSERT INTO `chat` VALUES (1,'2026-05-16 08:24:50',1,1,'提问1','回复1',1,1,'用户名1','upload/chat_uimage1.jpg,upload/chat_uimage2.jpg,upload/chat_uimage3.jpg',1),(2,'2026-05-16 08:24:50',2,2,'提问2','回复2',2,2,'用户名2','upload/chat_uimage2.jpg,upload/chat_uimage3.jpg,upload/chat_uimage4.jpg',2),(3,'2026-05-16 08:24:50',3,3,'提问3','回复3',3,3,'用户名3','upload/chat_uimage3.jpg,upload/chat_uimage4.jpg,upload/chat_uimage5.jpg',3),(4,'2026-05-16 08:24:50',4,4,'提问4','回复4',4,4,'用户名4','upload/chat_uimage4.jpg,upload/chat_uimage5.jpg,upload/chat_uimage6.jpg',4),(5,'2026-05-16 08:24:50',5,5,'提问5','回复5',5,5,'用户名5','upload/chat_uimage5.jpg,upload/chat_uimage6.jpg,upload/chat_uimage7.jpg',5),(6,'2026-05-16 08:24:50',6,6,'提问6','回复6',6,6,'用户名6','upload/chat_uimage6.jpg,upload/chat_uimage7.jpg,upload/chat_uimage8.jpg',6),(7,'2026-05-16 08:24:50',7,7,'提问7','回复7',7,7,'用户名7','upload/chat_uimage7.jpg,upload/chat_uimage8.jpg,upload/chat_uimage1.jpg',7),(8,'2026-05-16 08:24:50',8,8,'提问8','回复8',8,8,'用户名8','upload/chat_uimage8.jpg,upload/chat_uimage1.jpg,upload/chat_uimage2.jpg',8);
/*!40000 ALTER TABLE `chat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chathelper`
--

DROP TABLE IF EXISTS `chathelper`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `chathelper` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `ask` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '提问',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='聊天助手表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chathelper`
--

LOCK TABLES `chathelper` WRITE;
/*!40000 ALTER TABLE `chathelper` DISABLE KEYS */;
INSERT INTO `chathelper` VALUES (1,'2026-05-16 08:24:50','提问1','回复1'),(2,'2026-05-16 08:24:50','提问2','回复2'),(3,'2026-05-16 08:24:50','提问3','回复3'),(4,'2026-05-16 08:24:50','提问4','回复4'),(5,'2026-05-16 08:24:50','提问5','回复5'),(6,'2026-05-16 08:24:50','提问6','回复6'),(7,'2026-05-16 08:24:50','提问7','回复7'),(8,'2026-05-16 08:24:50','提问8','回复8');
/*!40000 ALTER TABLE `chathelper` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `config`
--

DROP TABLE IF EXISTS `config`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `config` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) NOT NULL COMMENT '配置参数名称',
  `value` varchar(200) DEFAULT NULL COMMENT '配置参数值',
  `url` varchar(500) DEFAULT NULL COMMENT 'url',
  `type` int(11) DEFAULT NULL COMMENT '参数类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=33 DEFAULT CHARSET=utf8 COMMENT='配置文件';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `config`
--

LOCK TABLES `config` WRITE;
/*!40000 ALTER TABLE `config` DISABLE KEYS */;
INSERT INTO `config` VALUES (1,'picture1','upload/picture1.jpg',NULL,1),(2,'picture2','upload/picture2.jpg',NULL,1),(3,'picture3','upload/picture3.jpg',NULL,1),(11,'baidu','{\"appId\":\"49214550\",\"apiKey\":\"7Otjpv2kn0ljQk45qXOXh5MO\",\"secretKey\":\"BMfbXRbTIVaB4C3SbRTtGqDv1wHDvyXS\"}',NULL,2),(14,'deepseek','{\"key\":\"sk-961af215e60e4f269c2808b3a55eb9e8\"}',NULL,2),(21,'bLoginBackgroundImg','',NULL,3),(22,'bRegisterBackgroundImg','',NULL,3),(23,'bIndexBackgroundImg','',NULL,3),(24,'bTopLogo','',NULL,3),(25,'bHomeLogo','',NULL,3),(29,'appLoginBackgroundImg','',NULL,3),(30,'appRegisterBackgroudImg','',NULL,3),(31,'appLoginLogo','',NULL,3),(32,'appRegLogo','',NULL,3);
/*!40000 ALTER TABLE `config` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `department`
--

DROP TABLE IF EXISTS `department`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `department` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `department` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '院系',
  PRIMARY KEY (`id`),
  UNIQUE KEY `department` (`department`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='院系';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `department`
--

LOCK TABLES `department` WRITE;
/*!40000 ALTER TABLE `department` DISABLE KEYS */;
INSERT INTO `department` VALUES (1,'2026-05-16 08:24:49','护理学院'),(2,'2026-05-16 08:24:49','音乐学院'),(3,'2026-05-16 08:24:49','艺术学院'),(4,'2026-05-16 08:24:49','美术学院'),(5,'2026-05-16 08:24:49','历史学院'),(6,'2026-05-16 08:24:49','新闻与传播学院'),(7,'2026-05-16 08:24:49','教育学院'),(8,'2026-05-16 08:24:49','管理学院');
/*!40000 ALTER TABLE `department` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discussexperimentalguide`
--

DROP TABLE IF EXISTS `discussexperimentalguide`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discussexperimentalguide` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验指导';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discussexperimentalguide`
--

LOCK TABLES `discussexperimentalguide` WRITE;
/*!40000 ALTER TABLE `discussexperimentalguide` DISABLE KEYS */;
/*!40000 ALTER TABLE `discussexperimentalguide` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `discusslaboratory`
--

DROP TABLE IF EXISTS `discusslaboratory`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `discusslaboratory` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `refid` bigint(20) NOT NULL COMMENT '关联表id',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `avatarurl` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `nickname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '评论内容',
  `score` double DEFAULT NULL COMMENT '评分',
  `reply` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `istop` int(11) DEFAULT '0' COMMENT '置顶(1:置顶,0:非置顶)',
  `tuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '赞用户ids',
  `cuserids` longtext COLLATE utf8mb4_unicode_ci COMMENT '踩用户ids',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `discusslaboratory`
--

LOCK TABLES `discusslaboratory` WRITE;
/*!40000 ALTER TABLE `discusslaboratory` DISABLE KEYS */;
/*!40000 ALTER TABLE `discusslaboratory` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipmentclassification`
--

DROP TABLE IF EXISTS `equipmentclassification`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `equipmentclassification` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备分类',
  PRIMARY KEY (`id`),
  UNIQUE KEY `equipmentclassification` (`equipmentclassification`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备分类';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipmentclassification`
--

LOCK TABLES `equipmentclassification` WRITE;
/*!40000 ALTER TABLE `equipmentclassification` DISABLE KEYS */;
INSERT INTO `equipmentclassification` VALUES (1,'2026-05-16 08:24:49','颗粒分析设备'),(2,'2026-05-16 08:24:49','搅拌设备'),(3,'2026-05-16 08:24:49','分离设备'),(4,'2026-05-16 08:24:49','分析仪器'),(5,'2026-05-16 08:24:49','防护设备'),(6,'2026-05-16 08:24:49','温控设备'),(7,'2026-05-16 08:24:49','免疫检测设备'),(8,'2026-05-16 08:24:49','设备分类8');
/*!40000 ALTER TABLE `equipmentclassification` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipmentreservation`
--

DROP TABLE IF EXISTS `equipmentreservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `equipmentreservation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `quantity` int(11) DEFAULT NULL COMMENT '借用数量',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `borrowtime` datetime DEFAULT NULL COMMENT '借用时间',
  `studentid` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `mobilephonenumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `returnstatus` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '归还状态',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `reservationnumber` (`reservationnumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipmentreservation`
--

LOCK TABLES `equipmentreservation` WRITE;
/*!40000 ALTER TABLE `equipmentreservation` DISABLE KEYS */;
INSERT INTO `equipmentreservation` VALUES (1,'2026-05-16 08:24:49','1111111111','EQ020','激光粒度仪','颗粒分析设备',24,'upload/equipmentreservation_实验室常见伤害分级急救处理流程1.jpg,upload/equipmentreservation_实验室常见伤害分级急救处理流程2.jpg,upload/equipmentreservation_实验室常见伤害分级急救处理流程3.jpg','Mastersizer3000','2026-05-16 16:24:49','001','吴磊','护理学院','13467890123','已归还','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','是',''),(2,'2026-05-16 08:24:49','2222222222','EQ011','磁力搅拌器','搅拌设备',44,'upload/equipmentreservation_实验室火灾报警疏散与救援预案1.jpg,upload/equipmentreservation_实验室火灾报警疏散与救援预案2.jpg,upload/equipmentreservation_实验室火灾报警疏散与救援预案3.jpg','RHbasic','2026-05-16 16:24:49','005','胡宇','音乐学院','13456789012','已归还','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','是',''),(3,'2026-05-16 08:24:49','3333333333','EQ007','高速离心机','分离设备',68,'upload/equipmentreservation_高压仪器气密性检查与泄压流程1.jpg,upload/equipmentreservation_高压仪器气密性检查与泄压流程2.jpg,upload/equipmentreservation_高压仪器气密性检查与泄压流程3.jpg','H1650-W','2026-05-16 16:24:49','006','林小雨','艺术学院','13556789012','已归还','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','是',''),(4,'2026-05-16 08:24:49','4444444444','EQ010','pH计','分析仪器',55,'upload/equipmentreservation_精密仪器防尘防潮与定期校准要求1.jpg,upload/equipmentreservation_精密仪器防尘防潮与定期校准要求2.jpg,upload/equipmentreservation_精密仪器防尘防潮与定期校准要求3.jpg','HQ40d','2026-05-16 16:24:49','003','王强','美术学院','13490123456','已归还','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','是',''),(5,'2026-05-16 08:24:49','5555555555','EQ008','生物安全柜','防护设备',72,'upload/equipmentreservation_电气火灾灭火器材选择与断电操作1.jpg,upload/equipmentreservation_电气火灾灭火器材选择与断电操作2.jpg,upload/equipmentreservation_电气火灾灭火器材选择与断电操作3.jpg','A2-4B1','2026-05-16 16:24:49','002','杨洁','历史学院','13590123456','已归还','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','是',''),(6,'2026-05-16 08:24:49','6666666666','EQ006','恒温培养箱','温控设备',58,'upload/equipmentreservation_电气设备接地电阻检测与绝缘防护1.jpg,upload/equipmentreservation_电气设备接地电阻检测与绝缘防护2.jpg,upload/equipmentreservation_电气设备接地电阻检测与绝缘防护3.jpg','DHP-9052','2026-05-16 16:24:49','004','张嘉怡','新闻与传播学院','13589012345','已归还','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','是',''),(7,'2026-05-16 08:24:49','7777777777','EQ014','酶标仪','免疫检测设备',92,'upload/equipmentreservation_化学品泄漏分级应急处置方法1.jpg,upload/equipmentreservation_化学品泄漏分级应急处置方法2.jpg,upload/equipmentreservation_化学品泄漏分级应急处置方法3.jpg','RT-6100','2026-05-16 16:24:49','007','郑晓琳','教育学院','13501234567','已归还','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','是',''),(8,'2026-05-16 08:24:49','8888888888','EQ015','旋转蒸发仪','分离设备',46,'upload/equipmentreservation_实验室危险化学品废弃物处置规范1.jpg,upload/equipmentreservation_实验室危险化学品废弃物处置规范2.jpg,upload/equipmentreservation_实验室危险化学品废弃物处置规范3.jpg','RE-52AA','2026-05-16 16:24:49','008','高雪','管理学院','13489012345','已归还','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','是','');
/*!40000 ALTER TABLE `equipmentreservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipmentreturn`
--

DROP TABLE IF EXISTS `equipmentreturn`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `equipmentreturn` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `quantity` int(11) DEFAULT NULL COMMENT '归还数量',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `returntime` datetime DEFAULT NULL COMMENT '归还时间',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备归还';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipmentreturn`
--

LOCK TABLES `equipmentreturn` WRITE;
/*!40000 ALTER TABLE `equipmentreturn` DISABLE KEYS */;
INSERT INTO `equipmentreturn` VALUES (1,'2026-05-16 08:24:49','预约编号1','EQ020','激光粒度仪','颗粒分析设备','护理学院',24,'upload/equipmentreturn_EQ0201.jpg,upload/equipmentreturn_EQ0202.jpg,upload/equipmentreturn_EQ0203.jpg','Mastersizer3000','001','吴磊','13467890123','2026-05-16 16:24:49','是',''),(2,'2026-05-16 08:24:49','预约编号2','EQ011','磁力搅拌器','搅拌设备','音乐学院',44,'upload/equipmentreturn_EQ0111.jpg,upload/equipmentreturn_EQ0112.jpg,upload/equipmentreturn_EQ0113.jpg','RHbasic','005','胡宇','13456789012','2026-05-16 16:24:49','是',''),(3,'2026-05-16 08:24:49','预约编号3','EQ007','高速离心机','分离设备','艺术学院',68,'upload/equipmentreturn_EQ0071.jpg,upload/equipmentreturn_EQ0072.jpg,upload/equipmentreturn_EQ0073.jpg','H1650-W','006','林小雨','13556789012','2026-05-16 16:24:49','是',''),(4,'2026-05-16 08:24:49','预约编号4','EQ010','pH计','分析仪器','美术学院',55,'upload/equipmentreturn_EQ0101.jpg,upload/equipmentreturn_EQ0102.jpg,upload/equipmentreturn_EQ0103.jpg','HQ40d','003','王强','13490123456','2026-05-16 16:24:49','是',''),(5,'2026-05-16 08:24:49','预约编号5','EQ008','生物安全柜','防护设备','历史学院',72,'upload/equipmentreturn_EQ0081.jpg,upload/equipmentreturn_EQ0082.jpg,upload/equipmentreturn_EQ0083.jpg','A2-4B1','002','杨洁','13590123456','2026-05-16 16:24:49','是',''),(6,'2026-05-16 08:24:49','预约编号6','EQ006','恒温培养箱','温控设备','新闻与传播学院',58,'upload/equipmentreturn_EQ0061.jpg,upload/equipmentreturn_EQ0062.jpg,upload/equipmentreturn_EQ0063.jpg','DHP-9052','004','张嘉怡','13589012345','2026-05-16 16:24:49','是',''),(7,'2026-05-16 08:24:49','预约编号7','EQ014','酶标仪','免疫检测设备','教育学院',92,'upload/equipmentreturn_EQ0141.jpg,upload/equipmentreturn_EQ0142.jpg,upload/equipmentreturn_EQ0143.jpg','RT-6100','007','郑晓琳','13501234567','2026-05-16 16:24:49','是',''),(8,'2026-05-16 08:24:49','预约编号8','EQ015','旋转蒸发仪','分离设备','管理学院',46,'upload/equipmentreturn_EQ0151.jpg,upload/equipmentreturn_EQ0152.jpg,upload/equipmentreturn_EQ0153.jpg','RE-52AA','008','高雪','13489012345','2026-05-16 16:24:49','是','');
/*!40000 ALTER TABLE `equipmentreturn` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `equipmentusagereport`
--

DROP TABLE IF EXISTS `equipmentusagereport`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `equipmentusagereport` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `reportingtime` datetime DEFAULT NULL COMMENT '上报时间',
  `studentid` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `usag` longtext COLLATE utf8mb4_unicode_ci COMMENT '使用情况',
  `wearandtearfeedback` longtext COLLATE utf8mb4_unicode_ci COMMENT '耗损反馈',
  PRIMARY KEY (`id`),
  UNIQUE KEY `reservationnumber` (`reservationnumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='设备使用报告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `equipmentusagereport`
--

LOCK TABLES `equipmentusagereport` WRITE;
/*!40000 ALTER TABLE `equipmentusagereport` DISABLE KEYS */;
INSERT INTO `equipmentusagereport` VALUES (1,'2026-05-16 08:24:49','1111111111','EQ020','激光粒度仪','颗粒分析设备','护理学院','upload/equipmentusagereport_实验室常见伤害分级急救处理流程1.jpg,upload/equipmentusagereport_实验室常见伤害分级急救处理流程2.jpg,upload/equipmentusagereport_实验室常见伤害分级急救处理流程3.jpg','Mastersizer3000','2026-05-16 16:24:49','001','吴磊','13467890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','耗损反馈1'),(2,'2026-05-16 08:24:49','2222222222','EQ011','磁力搅拌器','搅拌设备','音乐学院','upload/equipmentusagereport_实验室火灾报警疏散与救援预案1.jpg,upload/equipmentusagereport_实验室火灾报警疏散与救援预案2.jpg,upload/equipmentusagereport_实验室火灾报警疏散与救援预案3.jpg','RHbasic','2026-05-16 16:24:49','005','胡宇','13456789012','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','耗损反馈2'),(3,'2026-05-16 08:24:49','3333333333','EQ007','高速离心机','分离设备','艺术学院','upload/equipmentusagereport_高压仪器气密性检查与泄压流程1.jpg,upload/equipmentusagereport_高压仪器气密性检查与泄压流程2.jpg,upload/equipmentusagereport_高压仪器气密性检查与泄压流程3.jpg','H1650-W','2026-05-16 16:24:49','006','林小雨','13556789012','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','耗损反馈3'),(4,'2026-05-16 08:24:49','4444444444','EQ010','pH计','分析仪器','美术学院','upload/equipmentusagereport_精密仪器防尘防潮与定期校准要求1.jpg,upload/equipmentusagereport_精密仪器防尘防潮与定期校准要求2.jpg,upload/equipmentusagereport_精密仪器防尘防潮与定期校准要求3.jpg','HQ40d','2026-05-16 16:24:49','003','王强','13490123456','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','耗损反馈4'),(5,'2026-05-16 08:24:49','5555555555','EQ008','生物安全柜','防护设备','历史学院','upload/equipmentusagereport_电气火灾灭火器材选择与断电操作1.jpg,upload/equipmentusagereport_电气火灾灭火器材选择与断电操作2.jpg,upload/equipmentusagereport_电气火灾灭火器材选择与断电操作3.jpg','A2-4B1','2026-05-16 16:24:49','002','杨洁','13590123456','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','耗损反馈5'),(6,'2026-05-16 08:24:49','6666666666','EQ006','恒温培养箱','温控设备','新闻与传播学院','upload/equipmentusagereport_电气设备接地电阻检测与绝缘防护1.jpg,upload/equipmentusagereport_电气设备接地电阻检测与绝缘防护2.jpg,upload/equipmentusagereport_电气设备接地电阻检测与绝缘防护3.jpg','DHP-9052','2026-05-16 16:24:49','004','张嘉怡','13589012345','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','耗损反馈6'),(7,'2026-05-16 08:24:49','7777777777','EQ014','酶标仪','免疫检测设备','教育学院','upload/equipmentusagereport_化学品泄漏分级应急处置方法1.jpg,upload/equipmentusagereport_化学品泄漏分级应急处置方法2.jpg,upload/equipmentusagereport_化学品泄漏分级应急处置方法3.jpg','RT-6100','2026-05-16 16:24:49','007','郑晓琳','13501234567','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','耗损反馈7'),(8,'2026-05-16 08:24:49','8888888888','EQ015','旋转蒸发仪','分离设备','管理学院','upload/equipmentusagereport_实验室危险化学品废弃物处置规范1.jpg,upload/equipmentusagereport_实验室危险化学品废弃物处置规范2.jpg,upload/equipmentusagereport_实验室危险化学品废弃物处置规范3.jpg','RE-52AA','2026-05-16 16:24:49','008','高雪','13489012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','耗损反馈8');
/*!40000 ALTER TABLE `equipmentusagereport` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `experimentalequipment`
--

DROP TABLE IF EXISTS `experimentalequipment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `experimentalequipment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `quantity` int(11) DEFAULT NULL COMMENT '数量',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `storagelocation` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '存放地点',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `suitableforexperimentation` longtext COLLATE utf8mb4_unicode_ci COMMENT '适合实验',
  `instructionsforuse` longtext COLLATE utf8mb4_unicode_ci COMMENT '使用说明',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `onshelves` int(11) DEFAULT NULL COMMENT '上下架',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验设备';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `experimentalequipment`
--

LOCK TABLES `experimentalequipment` WRITE;
/*!40000 ALTER TABLE `experimentalequipment` DISABLE KEYS */;
INSERT INTO `experimentalequipment` VALUES (1,'2026-05-16 08:24:49','EQ020','激光粒度仪','颗粒分析设备',24,'upload/experimentalequipment_实验室常见伤害分级急救处理流程1.jpg,upload/experimentalequipment_实验室常见伤害分级急救处理流程2.jpg,upload/experimentalequipment_实验室常见伤害分级急救处理流程3.jpg','航空楼5层','Mastersizer3000','粒径分布检测','超声分散样品后测量','激光衍射粒度分析仪',1,1),(2,'2026-05-16 08:24:49','EQ011','磁力搅拌器','搅拌设备',44,'upload/experimentalequipment_实验室火灾报警疏散与救援预案1.jpg,upload/experimentalequipment_实验室火灾报警疏散与救援预案2.jpg,upload/experimentalequipment_实验室火灾报警疏散与救援预案3.jpg','光学楼3层','RHbasic','溶液混匀','调节转速旋钮至适当速度','数显磁力搅拌器',1,2),(3,'2026-05-16 08:24:49','EQ007','高速离心机','分离设备',68,'upload/experimentalequipment_高压仪器气密性检查与泄压流程1.jpg,upload/experimentalequipment_高压仪器气密性检查与泄压流程2.jpg,upload/experimentalequipment_高压仪器气密性检查与泄压流程3.jpg','工程楼2层','H1650-W','细胞分离','按离心力要求设置转速时间','台式高速离心机',1,3),(4,'2026-05-16 08:24:49','EQ010','pH计','分析仪器',55,'upload/experimentalequipment_精密仪器防尘防潮与定期校准要求1.jpg,upload/experimentalequipment_精密仪器防尘防潮与定期校准要求2.jpg,upload/experimentalequipment_精密仪器防尘防潮与定期校准要求3.jpg','科研楼4层','HQ40d','溶液酸碱度测定','校准后插入样品搅拌读数','便携式pH测定仪',1,4),(5,'2026-05-16 08:24:49','EQ008','生物安全柜','防护设备',72,'upload/experimentalequipment_电气火灾灭火器材选择与断电操作1.jpg,upload/experimentalequipment_电气火灾灭火器材选择与断电操作2.jpg,upload/experimentalequipment_电气火灾灭火器材选择与断电操作3.jpg','能源楼3层','A2-4B1','病原体操作','开机自净15min后操作','二级生物安全柜',1,5),(6,'2026-05-16 08:24:49','EQ006','恒温培养箱','温控设备',58,'upload/experimentalequipment_电气设备接地电阻检测与绝缘防护1.jpg,upload/experimentalequipment_电气设备接地电阻检测与绝缘防护2.jpg,upload/experimentalequipment_电气设备接地电阻检测与绝缘防护3.jpg','机械楼3层','DHP-9052','微生物培养','设定37℃恒温培养','电热恒温培养箱',1,6),(7,'2026-05-16 08:24:49','EQ014','酶标仪','免疫检测设备',92,'upload/experimentalequipment_化学品泄漏分级应急处置方法1.jpg,upload/experimentalequipment_化学品泄漏分级应急处置方法2.jpg,upload/experimentalequipment_化学品泄漏分级应急处置方法3.jpg','电信楼5层','RT-6100','ELISA实验','设置450nm波长检测','全自动酶标分析仪',1,7),(8,'2026-05-16 08:24:49','EQ015','旋转蒸发仪','分离设备',46,'upload/experimentalequipment_实验室危险化学品废弃物处置规范1.jpg,upload/experimentalequipment_实验室危险化学品废弃物处置规范2.jpg,upload/experimentalequipment_实验室危险化学品废弃物处置规范3.jpg','生物楼1层','RE-52AA','溶剂蒸馏','调节转速水浴温度真空度','旋转蒸发装置',1,8);
/*!40000 ALTER TABLE `experimentalequipment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `experimentalguide`
--

DROP TABLE IF EXISTS `experimentalguide`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `experimentalguide` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `knowledgetitle` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '知识标题',
  `knowledgetype` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '知识类型',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `knowledgerequirements` longtext COLLATE utf8mb4_unicode_ci COMMENT '知识点要求',
  `precautions` longtext COLLATE utf8mb4_unicode_ci COMMENT '注意事项',
  `details` longtext COLLATE utf8mb4_unicode_ci COMMENT '详情',
  `teacheraccount` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教师账号',
  `teachersname` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教师姓名',
  `operationvideo` longtext COLLATE utf8mb4_unicode_ci COMMENT '操作视频',
  `thumbsupnum` int(11) DEFAULT '0' COMMENT '赞',
  `crazilynum` int(11) DEFAULT '0' COMMENT '踩',
  `clicknum` int(11) DEFAULT '0' COMMENT '点击次数',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验指导';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `experimentalguide`
--

LOCK TABLES `experimentalguide` WRITE;
/*!40000 ALTER TABLE `experimentalguide` DISABLE KEYS */;
INSERT INTO `experimentalguide` VALUES (1,'2026-05-16 08:24:50','实验室常见伤害分级急救处理流程','应急','upload/experimentalguide_实验室常见伤害分级急救处理流程1.jpg,upload/experimentalguide_实验室常见伤害分级急救处理流程2.jpg,upload/experimentalguide_实验室常见伤害分级急救处理流程3.jpg','能正确实施初级急救，避免二次伤害','介绍实验室常见人员伤害的急救要点与送医注意事项','讲解化学灼伤的冲洗时间（≥15分钟，酸碱灼伤区分中和剂），机械割伤的止血包扎方法（加压止血+无菌纱布覆盖），有毒气体中毒的人员转移措施（移至通风处）及吸氧方法，重伤人员送医时的病情说明要点（伤害类型、接触化学品名称）','001','吴磊','',1,1,1,0,1),(2,'2026-05-16 08:24:50','实验室火灾报警疏散与救援预案','应急','upload/experimentalguide_实验室火灾报警疏散与救援预案1.jpg,upload/experimentalguide_实验室火灾报警疏散与救援预案2.jpg,upload/experimentalguide_实验室火灾报警疏散与救援预案3.jpg','熟悉应急预案内容，参与每月应急演练','说明实验室火灾应急预案的核心内容与演练要求','讲解火灾报警的关键信息（地点、火情类型、人员被困情况），人员疏散的优先顺序（先疏散危险区域人员），疏散路线的标识要求，初期火灾的扑救分工（安全员负责控火，管理人员负责疏散），重伤人员的转移救护方法，火灾后的事故调查流程','005','胡宇','',2,2,2,0,2),(3,'2026-05-16 08:24:50','高压仪器气密性检查与泄压流程','仪器','upload/experimentalguide_高压仪器气密性检查与泄压流程1.jpg,upload/experimentalguide_高压仪器气密性检查与泄压流程2.jpg,upload/experimentalguide_高压仪器气密性检查与泄压流程3.jpg','严格按规程操作，定期校验压力表与安全阀','介绍高压仪器的工作原理与安全操作准则','讲解仪器使用前的气密性检测方法（压力保压10分钟无压降），压力参数的设定范围（灭菌锅常规0.1MPa），运行过程中的压力监测频次，结束后的缓慢泄压操作（严禁快速放气），故障情况下的紧急停机按钮位置','006','林小雨','',3,3,3,0,3),(4,'2026-05-16 08:24:50','精密仪器防尘防潮与定期校准要求','仪器','upload/experimentalguide_精密仪器防尘防潮与定期校准要求1.jpg,upload/experimentalguide_精密仪器防尘防潮与定期校准要求2.jpg,upload/experimentalguide_精密仪器防尘防潮与定期校准要求3.jpg','熟练掌握仪器维护技能，确保测量数据精准','说明精密仪器的存放环境要求与维护校准制度','讲解精密仪器的存放环境参数（温度18-25℃，湿度40%-60%），日常清洁的工具选择（无尘布、专用清洁剂），校准周期（天平每月校准1次），校准标准的选用要求，维护校准记录的存档规范','003','王强','',4,4,4,0,4),(5,'2026-05-16 08:24:50','电气火灾灭火器材选择与断电操作','电气','upload/experimentalguide_电气火灾灭火器材选择与断电操作1.jpg,upload/experimentalguide_电气火灾灭火器材选择与断电操作2.jpg,upload/experimentalguide_电气火灾灭火器材选择与断电操作3.jpg','能快速识别电气火灾隐患，正确处置初期火情','介绍电气火灾的成因分析与应急处置要点','讲解电气设备的散热通风要求，线路老化的排查周期（每季度1次），短路火灾的预防措施（加装短路保护器），电气火灾发生时的断电操作步骤（切断总电源），二氧化碳、干粉灭火器的正确使用方法，严禁用水扑救带电火灾的规定','002','杨洁','',5,5,5,0,5),(6,'2026-05-16 08:24:50','电气设备接地电阻检测与绝缘防护','电气','upload/experimentalguide_电气设备接地电阻检测与绝缘防护1.jpg,upload/experimentalguide_电气设备接地电阻检测与绝缘防护2.jpg,upload/experimentalguide_电气设备接地电阻检测与绝缘防护3.jpg','定期检测接地绝缘性能，及时消除电气安全隐患','阐述电气设备接地绝缘的重要性与检测规范','讲解接地装置的安装要求（接地极深度≥2米），接地电阻的检测周期（每年至少1次，标准值≤4Ω），电气设备绝缘层的检查方法（外观检查+绝缘摇表测试），破损绝缘层的修复措施，潮湿环境下的电气防护（加装漏电保护器）','004','张嘉怡','',6,6,6,0,6),(7,'2026-05-16 08:24:50','化学品泄漏分级应急处置方法','化学品','upload/experimentalguide_化学品泄漏分级应急处置方法1.jpg,upload/experimentalguide_化学品泄漏分级应急处置方法2.jpg,upload/experimentalguide_化学品泄漏分级应急处置方法3.jpg','能快速启动泄漏应急预案，正确选用处置器材','介绍各类化学品泄漏后的紧急处理流程与人员防护要点','讲解易燃液体泄漏时的火源控制、吸附棉使用方法；腐蚀性化学品泄漏时的中和剂选择（酸泄漏用碳酸氢钠）；有毒化学品泄漏时的人员疏散半径（≥50米）及防护装备穿戴要求，泄漏废弃物的分类收集规范','007','郑晓琳','',7,7,7,0,7),(8,'2026-05-16 08:24:50','实验室危险化学品废弃物处置规范','化学品','upload/experimentalguide_实验室危险化学品废弃物处置规范1.jpg,upload/experimentalguide_实验室危险化学品废弃物处置规范2.jpg,upload/experimentalguide_实验室危险化学品废弃物处置规范3.jpg','严格执行废弃物分类管理制度，完善处置台账','阐述化学品废弃物处理的环保要求与安全管理规范','讲解废弃物分类容器的材质选择（强酸用耐酸容器），标签标注信息（成分、危害、产生时间），临时储存时限（≤7天），委托有资质单位处置的流程及合同备案要求，严禁随意倾倒或掩埋废弃物','008','高雪','',8,8,8,0,8);
/*!40000 ALTER TABLE `experimentalguide` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `hiddendangerhandling`
--

DROP TABLE IF EXISTS `hiddendangerhandling`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `hiddendangerhandling` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `appointmentdate` date DEFAULT NULL COMMENT '预约日期',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `reportingtime` datetime DEFAULT NULL COMMENT '上报时间',
  `potentialsafetyhazard` longtext COLLATE utf8mb4_unicode_ci COMMENT '安全隐患',
  `reallifephoto` longtext COLLATE utf8mb4_unicode_ci COMMENT '实拍照片',
  `processingtime` datetime DEFAULT NULL COMMENT '处理时间',
  `hiddendangerhandling` longtext COLLATE utf8mb4_unicode_ci COMMENT '隐患处理',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='隐患处理';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `hiddendangerhandling`
--

LOCK TABLES `hiddendangerhandling` WRITE;
/*!40000 ALTER TABLE `hiddendangerhandling` DISABLE KEYS */;
INSERT INTO `hiddendangerhandling` VALUES (1,'2026-05-16 08:24:50','预约编号1','4002','航空实验室','应用研究','护理学院','航空楼5层','001','吴磊','15267890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-05-16','时间段1','2026-05-16 16:24:50','安全隐患1','upload/hiddendangerhandling_航空实验室1.jpg,upload/hiddendangerhandling_航空实验室2.jpg,upload/hiddendangerhandling_航空实验室3.jpg','2026-05-16 16:24:50','隐患处理1'),(2,'2026-05-16 08:24:50','预约编号2','4004','光学实验室','应用研究','音乐学院','光学楼3层','005','胡宇','13987654321','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','2026-05-16','时间段2','2026-05-16 16:24:50','安全隐患2','upload/hiddendangerhandling_光学实验室1.jpg,upload/hiddendangerhandling_光学实验室2.jpg,upload/hiddendangerhandling_光学实验室3.jpg','2026-05-16 16:24:50','隐患处理2'),(3,'2026-05-16 08:24:50','预约编号3','4001','材料测试室','应用研究','艺术学院','工程楼2层','006','林小雨','15178901234','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-05-16','时间段3','2026-05-16 16:24:50','安全隐患3','upload/hiddendangerhandling_材料测试室1.jpg,upload/hiddendangerhandling_材料测试室2.jpg,upload/hiddendangerhandling_材料测试室3.jpg','2026-05-16 16:24:50','隐患处理3'),(4,'2026-05-16 08:24:50','预约编号4','4008','医学影像室','应用研究','美术学院','科研楼4层','003','王强','13678901234','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-05-16','时间段4','2026-05-16 16:24:50','安全隐患4','upload/hiddendangerhandling_医学影像室1.jpg,upload/hiddendangerhandling_医学影像室2.jpg,upload/hiddendangerhandling_医学影像室3.jpg','2026-05-16 16:24:50','隐患处理4'),(5,'2026-05-16 08:24:50','预约编号5','4005','能源实验室','基础研究','历史学院','能源楼3层','002','杨洁','13276543210','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-05-16','时间段5','2026-05-16 16:24:50','安全隐患5','upload/hiddendangerhandling_能源实验室1.jpg,upload/hiddendangerhandling_能源实验室2.jpg,upload/hiddendangerhandling_能源实验室3.jpg','2026-05-16 16:24:50','隐患处理5'),(6,'2026-05-16 08:24:50','预约编号6','4003','力学实验室','应用研究','新闻与传播学院','机械楼3层','004','张嘉怡','13290123456','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-05-16','时间段6','2026-05-16 16:24:50','安全隐患6','upload/hiddendangerhandling_力学实验室1.jpg,upload/hiddendangerhandling_力学实验室2.jpg,upload/hiddendangerhandling_力学实验室3.jpg','2026-05-16 16:24:50','隐患处理6'),(7,'2026-05-16 08:24:50','预约编号7','4006','电子测试室','检测服务','教育学院','电信楼5层','007','郑晓琳','13890123456','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','2026-05-16','时间段7','2026-05-16 16:24:50','安全隐患7','upload/hiddendangerhandling_电子测试室1.jpg,upload/hiddendangerhandling_电子测试室2.jpg,upload/hiddendangerhandling_电子测试室3.jpg','2026-05-16 16:24:50','隐患处理7'),(8,'2026-05-16 08:24:50','预约编号8','4007','微生物室','应用研究','管理学院','生物楼1层','008','高雪','13189012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-05-16','时间段8','2026-05-16 16:24:50','安全隐患8','upload/hiddendangerhandling_微生物室1.jpg,upload/hiddendangerhandling_微生物室2.jpg,upload/hiddendangerhandling_微生物室3.jpg','2026-05-16 16:24:50','隐患处理8');
/*!40000 ALTER TABLE `hiddendangerhandling` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `inspectionrecord`
--

DROP TABLE IF EXISTS `inspectionrecord`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `inspectionrecord` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `instrumentconfiguration` longtext COLLATE utf8mb4_unicode_ci COMMENT '仪器配置',
  `onsitephotos` longtext COLLATE utf8mb4_unicode_ci COMMENT '现场照片',
  `inspectionproject` longtext COLLATE utf8mb4_unicode_ci COMMENT '巡查项目',
  `inspectiontime` datetime DEFAULT NULL COMMENT '巡查时间',
  `inspectionrecord` longtext COLLATE utf8mb4_unicode_ci COMMENT '巡查记录',
  PRIMARY KEY (`id`),
  UNIQUE KEY `num` (`num`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='巡查记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `inspectionrecord`
--

LOCK TABLES `inspectionrecord` WRITE;
/*!40000 ALTER TABLE `inspectionrecord` DISABLE KEYS */;
INSERT INTO `inspectionrecord` VALUES (1,'2026-05-16 08:24:50','4002','航空实验室','应用研究','护理学院','航空楼5层','风洞实验装置','upload/inspectionrecord_航空实验室1.jpg,upload/inspectionrecord_航空实验室2.jpg,upload/inspectionrecord_航空实验室3.jpg','巡查项目1','2026-05-16 16:24:50','大型实验区'),(2,'2026-05-16 08:24:50','4004','光学实验室','应用研究','音乐学院','光学楼3层','激光器光谱仪','upload/inspectionrecord_光学实验室1.jpg,upload/inspectionrecord_光学实验室2.jpg,upload/inspectionrecord_光学实验室3.jpg','巡查项目2','2026-05-16 16:24:50','暗室设计'),(3,'2026-05-16 08:24:50','4001','材料测试室','应用研究','艺术学院','工程楼2层','光谱仪拉力机','upload/inspectionrecord_材料测试室1.jpg,upload/inspectionrecord_材料测试室2.jpg,upload/inspectionrecord_材料测试室3.jpg','巡查项目3','2026-05-16 16:24:50','通风良好'),(4,'2026-05-16 08:24:50','4008','医学影像室','应用研究','美术学院','科研楼4层','CT模拟器超声仪','upload/inspectionrecord_医学影像室1.jpg,upload/inspectionrecord_医学影像室2.jpg,upload/inspectionrecord_医学影像室3.jpg','巡查项目4','2026-05-16 16:24:50','铅防护墙体'),(5,'2026-05-16 08:24:50','4005','能源实验室','基础研究','历史学院','能源楼3层','燃料电池测试仪','upload/inspectionrecord_能源实验室1.jpg,upload/inspectionrecord_能源实验室2.jpg,upload/inspectionrecord_能源实验室3.jpg','巡查项目5','2026-05-16 16:24:50','通风系统完善'),(6,'2026-05-16 08:24:50','4003','力学实验室','应用研究','新闻与传播学院','机械楼3层','万能试验机','upload/inspectionrecord_力学实验室1.jpg,upload/inspectionrecord_力学实验室2.jpg,upload/inspectionrecord_力学实验室3.jpg','巡查项目6','2026-05-16 16:24:50','重型设备区'),(7,'2026-05-16 08:24:50','4006','电子测试室','检测服务','教育学院','电信楼5层','示波器信号发生器','upload/inspectionrecord_电子测试室1.jpg,upload/inspectionrecord_电子测试室2.jpg,upload/inspectionrecord_电子测试室3.jpg','巡查项目7','2026-05-16 16:24:50','防静电地板'),(8,'2026-05-16 08:24:50','4007','微生物室','应用研究','管理学院','生物楼1层','生物安全柜培养箱','upload/inspectionrecord_微生物室1.jpg,upload/inspectionrecord_微生物室2.jpg,upload/inspectionrecord_微生物室3.jpg','巡查项目8','2026-05-16 16:24:50','负压洁净');
/*!40000 ALTER TABLE `inspectionrecord` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `laboratory`
--

DROP TABLE IF EXISTS `laboratory`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `laboratory` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `instrumentconfiguration` longtext COLLATE utf8mb4_unicode_ci COMMENT '仪器配置',
  `capacity` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '容量',
  `reduciblenum` int(11) DEFAULT NULL COMMENT '可预约次数',
  `openinghours` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '开放时间',
  `appointmentrules` longtext COLLATE utf8mb4_unicode_ci COMMENT '预约规则',
  `environmentintroduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '环境介绍',
  `discussnum` int(11) DEFAULT '0' COMMENT '评论数',
  `totalscore` double DEFAULT '0' COMMENT '评分',
  `storeupnum` int(11) DEFAULT '0' COMMENT '收藏数',
  PRIMARY KEY (`id`),
  UNIQUE KEY `num` (`num`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `laboratory`
--

LOCK TABLES `laboratory` WRITE;
/*!40000 ALTER TABLE `laboratory` DISABLE KEYS */;
INSERT INTO `laboratory` VALUES (1,'2026-05-16 08:24:49','4002','航空实验室','应用研究','upload/laboratory_航空实验室1.jpg,upload/laboratory_航空实验室2.jpg,upload/laboratory_航空实验室3.jpg','航空楼5层','风洞实验装置','容量1',1,'开放时间1','高压气源安全','大型实验区',0,0,1),(2,'2026-05-16 08:24:49','4004','光学实验室','应用研究','upload/laboratory_光学实验室1.jpg,upload/laboratory_光学实验室2.jpg,upload/laboratory_光学实验室3.jpg','光学楼3层','激光器光谱仪','容量2',2,'开放时间2','激光安全防护','暗室设计',0,0,2),(3,'2026-05-16 08:24:49','4001','材料测试室','应用研究','upload/laboratory_材料测试室1.jpg,upload/laboratory_材料测试室2.jpg,upload/laboratory_材料测试室3.jpg','工程楼2层','光谱仪拉力机','容量3',3,'开放时间3','禁止明火操作','通风良好',0,0,3),(4,'2026-05-16 08:24:49','4008','医学影像室','应用研究','upload/laboratory_医学影像室1.jpg,upload/laboratory_医学影像室2.jpg,upload/laboratory_医学影像室3.jpg','科研楼4层','CT模拟器超声仪','容量4',4,'开放时间4','辐射安全防护','铅防护墙体',0,0,4),(5,'2026-05-16 08:24:49','4005','能源实验室','基础研究','upload/laboratory_能源实验室1.jpg,upload/laboratory_能源实验室2.jpg,upload/laboratory_能源实验室3.jpg','能源楼3层','燃料电池测试仪','容量5',5,'开放时间5','高压设备规范','通风系统完善',0,0,5),(6,'2026-05-16 08:24:49','4003','力学实验室','应用研究','upload/laboratory_力学实验室1.jpg,upload/laboratory_力学实验室2.jpg,upload/laboratory_力学实验室3.jpg','机械楼3层','万能试验机','容量6',6,'开放时间6','操作规范培训','重型设备区',0,0,6),(7,'2026-05-16 08:24:49','4006','电子测试室','检测服务','upload/laboratory_电子测试室1.jpg,upload/laboratory_电子测试室2.jpg,upload/laboratory_电子测试室3.jpg','电信楼5层','示波器信号发生器','容量7',7,'开放时间7','接地保护到位','防静电地板',0,0,7),(8,'2026-05-16 08:24:49','4007','微生物室','应用研究','upload/laboratory_微生物室1.jpg,upload/laboratory_微生物室2.jpg,upload/laboratory_微生物室3.jpg','生物楼1层','生物安全柜培养箱','容量8',8,'开放时间8','严格无菌操作','负压洁净',0,0,8);
/*!40000 ALTER TABLE `laboratory` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `laboratoryevaluation`
--

DROP TABLE IF EXISTS `laboratoryevaluation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `laboratoryevaluation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `appointmentdate` date DEFAULT NULL COMMENT '预约日期',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `experimentalenvironment` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验环境',
  `evaluationcontent` longtext COLLATE utf8mb4_unicode_ci COMMENT '评价内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室评价';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `laboratoryevaluation`
--

LOCK TABLES `laboratoryevaluation` WRITE;
/*!40000 ALTER TABLE `laboratoryevaluation` DISABLE KEYS */;
INSERT INTO `laboratoryevaluation` VALUES (1,'2026-05-16 08:24:49','4002','预约编号1','航空实验室','应用研究','upload/laboratoryevaluation_航空实验室1.jpg,upload/laboratoryevaluation_航空实验室2.jpg,upload/laboratoryevaluation_航空实验室3.jpg','护理学院','航空楼5层','001','吴磊','15267890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-05-16','时间段1','5','评价内容1'),(2,'2026-05-16 08:24:49','4004','预约编号2','光学实验室','应用研究','upload/laboratoryevaluation_光学实验室1.jpg,upload/laboratoryevaluation_光学实验室2.jpg,upload/laboratoryevaluation_光学实验室3.jpg','音乐学院','光学楼3层','005','胡宇','13987654321','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','2026-05-16','时间段2','5','评价内容2'),(3,'2026-05-16 08:24:49','4001','预约编号3','材料测试室','应用研究','upload/laboratoryevaluation_材料测试室1.jpg,upload/laboratoryevaluation_材料测试室2.jpg,upload/laboratoryevaluation_材料测试室3.jpg','艺术学院','工程楼2层','006','林小雨','15178901234','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-05-16','时间段3','5','评价内容3'),(4,'2026-05-16 08:24:49','4008','预约编号4','医学影像室','应用研究','upload/laboratoryevaluation_医学影像室1.jpg,upload/laboratoryevaluation_医学影像室2.jpg,upload/laboratoryevaluation_医学影像室3.jpg','美术学院','科研楼4层','003','王强','13678901234','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-05-16','时间段4','5','评价内容4'),(5,'2026-05-16 08:24:49','4005','预约编号5','能源实验室','基础研究','upload/laboratoryevaluation_能源实验室1.jpg,upload/laboratoryevaluation_能源实验室2.jpg,upload/laboratoryevaluation_能源实验室3.jpg','历史学院','能源楼3层','002','杨洁','13276543210','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-05-16','时间段5','5','评价内容5'),(6,'2026-05-16 08:24:49','4003','预约编号6','力学实验室','应用研究','upload/laboratoryevaluation_力学实验室1.jpg,upload/laboratoryevaluation_力学实验室2.jpg,upload/laboratoryevaluation_力学实验室3.jpg','新闻与传播学院','机械楼3层','004','张嘉怡','13290123456','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-05-16','时间段6','5','评价内容6'),(7,'2026-05-16 08:24:49','4006','预约编号7','电子测试室','检测服务','upload/laboratoryevaluation_电子测试室1.jpg,upload/laboratoryevaluation_电子测试室2.jpg,upload/laboratoryevaluation_电子测试室3.jpg','教育学院','电信楼5层','007','郑晓琳','13890123456','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','2026-05-16','时间段7','5','评价内容7'),(8,'2026-05-16 08:24:49','4007','预约编号8','微生物室','应用研究','upload/laboratoryevaluation_微生物室1.jpg,upload/laboratoryevaluation_微生物室2.jpg,upload/laboratoryevaluation_微生物室3.jpg','管理学院','生物楼1层','008','高雪','13189012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-05-16','时间段8','5','评价内容8');
/*!40000 ALTER TABLE `laboratoryevaluation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `laboratorysignin`
--

DROP TABLE IF EXISTS `laboratorysignin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `laboratorysignin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `appointmentdate` date DEFAULT NULL COMMENT '预约日期',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `checkinstatus` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '签到状态',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室签到';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `laboratorysignin`
--

LOCK TABLES `laboratorysignin` WRITE;
/*!40000 ALTER TABLE `laboratorysignin` DISABLE KEYS */;
INSERT INTO `laboratorysignin` VALUES (1,'2026-05-16 08:24:49','4002','预约编号1','航空实验室','应用研究','upload/laboratorysignin_航空实验室1.jpg,upload/laboratorysignin_航空实验室2.jpg,upload/laboratorysignin_航空实验室3.jpg','护理学院','航空楼5层','001','吴磊','15267890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-05-16','时间段1','已签到'),(2,'2026-05-16 08:24:49','4004','预约编号2','光学实验室','应用研究','upload/laboratorysignin_光学实验室1.jpg,upload/laboratorysignin_光学实验室2.jpg,upload/laboratorysignin_光学实验室3.jpg','音乐学院','光学楼3层','005','胡宇','13987654321','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','2026-05-16','时间段2','已签到'),(3,'2026-05-16 08:24:49','4001','预约编号3','材料测试室','应用研究','upload/laboratorysignin_材料测试室1.jpg,upload/laboratorysignin_材料测试室2.jpg,upload/laboratorysignin_材料测试室3.jpg','艺术学院','工程楼2层','006','林小雨','15178901234','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-05-16','时间段3','已签到'),(4,'2026-05-16 08:24:49','4008','预约编号4','医学影像室','应用研究','upload/laboratorysignin_医学影像室1.jpg,upload/laboratorysignin_医学影像室2.jpg,upload/laboratorysignin_医学影像室3.jpg','美术学院','科研楼4层','003','王强','13678901234','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-05-16','时间段4','已签到'),(5,'2026-05-16 08:24:49','4005','预约编号5','能源实验室','基础研究','upload/laboratorysignin_能源实验室1.jpg,upload/laboratorysignin_能源实验室2.jpg,upload/laboratorysignin_能源实验室3.jpg','历史学院','能源楼3层','002','杨洁','13276543210','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-05-16','时间段5','已签到'),(6,'2026-05-16 08:24:49','4003','预约编号6','力学实验室','应用研究','upload/laboratorysignin_力学实验室1.jpg,upload/laboratorysignin_力学实验室2.jpg,upload/laboratorysignin_力学实验室3.jpg','新闻与传播学院','机械楼3层','004','张嘉怡','13290123456','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-05-16','时间段6','已签到'),(7,'2026-05-16 08:24:49','4006','预约编号7','电子测试室','检测服务','upload/laboratorysignin_电子测试室1.jpg,upload/laboratorysignin_电子测试室2.jpg,upload/laboratorysignin_电子测试室3.jpg','教育学院','电信楼5层','007','郑晓琳','13890123456','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','2026-05-16','时间段7','已签到'),(8,'2026-05-16 08:24:49','4007','预约编号8','微生物室','应用研究','upload/laboratorysignin_微生物室1.jpg,upload/laboratorysignin_微生物室2.jpg,upload/laboratorysignin_微生物室3.jpg','管理学院','生物楼1层','008','高雪','13189012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-05-16','时间段8','已签到');
/*!40000 ALTER TABLE `laboratorysignin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `labreservation`
--

DROP TABLE IF EXISTS `labreservation`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `labreservation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `purpose` longtext COLLATE utf8mb4_unicode_ci COMMENT '用途',
  `appointmentdate` date DEFAULT NULL COMMENT '预约时间',
  `timeperiod` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '时间段',
  `checkinstatus` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '签到状态',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `reservationnumber` (`reservationnumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='实验室预约';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `labreservation`
--

LOCK TABLES `labreservation` WRITE;
/*!40000 ALTER TABLE `labreservation` DISABLE KEYS */;
INSERT INTO `labreservation` VALUES (1,'2026-05-16 08:24:49','4002','1111111111','航空实验室','应用研究','upload/labreservation_航空实验室1.jpg,upload/labreservation_航空实验室2.jpg,upload/labreservation_航空实验室3.jpg','航空楼5层','001','护理学院','吴磊','15267890123','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','2026-05-16','8:00-10:00','已签到','是',''),(2,'2026-05-16 08:24:49','4004','2222222222','光学实验室','应用研究','upload/labreservation_光学实验室1.jpg,upload/labreservation_光学实验室2.jpg,upload/labreservation_光学实验室3.jpg','光学楼3层','005','音乐学院','胡宇','13987654321','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','2026-05-16','8:00-10:00','已签到','是',''),(3,'2026-05-16 08:24:49','4001','3333333333','材料测试室','应用研究','upload/labreservation_材料测试室1.jpg,upload/labreservation_材料测试室2.jpg,upload/labreservation_材料测试室3.jpg','工程楼2层','006','艺术学院','林小雨','15178901234','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','2026-05-16','8:00-10:00','已签到','是',''),(4,'2026-05-16 08:24:49','4008','4444444444','医学影像室','应用研究','upload/labreservation_医学影像室1.jpg,upload/labreservation_医学影像室2.jpg,upload/labreservation_医学影像室3.jpg','科研楼4层','003','美术学院','王强','13678901234','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','2026-05-16','8:00-10:00','已签到','是',''),(5,'2026-05-16 08:24:49','4005','5555555555','能源实验室','基础研究','upload/labreservation_能源实验室1.jpg,upload/labreservation_能源实验室2.jpg,upload/labreservation_能源实验室3.jpg','能源楼3层','002','历史学院','杨洁','13276543210','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','2026-05-16','8:00-10:00','已签到','是',''),(6,'2026-05-16 08:24:49','4003','6666666666','力学实验室','应用研究','upload/labreservation_力学实验室1.jpg,upload/labreservation_力学实验室2.jpg,upload/labreservation_力学实验室3.jpg','机械楼3层','004','新闻与传播学院','张嘉怡','13290123456','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','2026-05-16','8:00-10:00','已签到','是',''),(7,'2026-05-16 08:24:49','4006','7777777777','电子测试室','检测服务','upload/labreservation_电子测试室1.jpg,upload/labreservation_电子测试室2.jpg,upload/labreservation_电子测试室3.jpg','电信楼5层','007','教育学院','郑晓琳','13890123456','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','2026-05-16','8:00-10:00','已签到','是',''),(8,'2026-05-16 08:24:49','4007','8888888888','微生物室','应用研究','upload/labreservation_微生物室1.jpg,upload/labreservation_微生物室2.jpg,upload/labreservation_微生物室3.jpg','生物楼1层','008','管理学院','高雪','13189012345','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','2026-05-16','8:00-10:00','已签到','是','');
/*!40000 ALTER TABLE `labreservation` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `maintenancerecord`
--

DROP TABLE IF EXISTS `maintenancerecord`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `maintenancerecord` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `maintenancenumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '维护编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `maintenancetime` datetime DEFAULT NULL COMMENT '维护时间',
  `maintenancerecord` longtext COLLATE utf8mb4_unicode_ci COMMENT '维护记录',
  PRIMARY KEY (`id`),
  UNIQUE KEY `maintenancenumber` (`maintenancenumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='维护记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `maintenancerecord`
--

LOCK TABLES `maintenancerecord` WRITE;
/*!40000 ALTER TABLE `maintenancerecord` DISABLE KEYS */;
INSERT INTO `maintenancerecord` VALUES (1,'2026-05-16 08:24:49','1111111111','EQ020','激光粒度仪','颗粒分析设备','Mastersizer3000','upload/maintenancerecord_EQ0201.jpg,upload/maintenancerecord_EQ0202.jpg,upload/maintenancerecord_EQ0203.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。'),(2,'2026-05-16 08:24:49','2222222222','EQ011','磁力搅拌器','搅拌设备','RHbasic','upload/maintenancerecord_EQ0111.jpg,upload/maintenancerecord_EQ0112.jpg,upload/maintenancerecord_EQ0113.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。'),(3,'2026-05-16 08:24:49','3333333333','EQ007','高速离心机','分离设备','H1650-W','upload/maintenancerecord_EQ0071.jpg,upload/maintenancerecord_EQ0072.jpg,upload/maintenancerecord_EQ0073.jpg','2026-05-16 16:24:49','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​'),(4,'2026-05-16 08:24:49','4444444444','EQ010','pH计','分析仪器','HQ40d','upload/maintenancerecord_EQ0101.jpg,upload/maintenancerecord_EQ0102.jpg,upload/maintenancerecord_EQ0103.jpg','2026-05-16 16:24:49','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。'),(5,'2026-05-16 08:24:49','5555555555','EQ008','生物安全柜','防护设备','A2-4B1','upload/maintenancerecord_EQ0081.jpg,upload/maintenancerecord_EQ0082.jpg,upload/maintenancerecord_EQ0083.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。'),(6,'2026-05-16 08:24:49','6666666666','EQ006','恒温培养箱','温控设备','DHP-9052','upload/maintenancerecord_EQ0061.jpg,upload/maintenancerecord_EQ0062.jpg,upload/maintenancerecord_EQ0063.jpg','2026-05-16 16:24:49','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n'),(7,'2026-05-16 08:24:49','7777777777','EQ014','酶标仪','免疫检测设备','RT-6100','upload/maintenancerecord_EQ0141.jpg,upload/maintenancerecord_EQ0142.jpg,upload/maintenancerecord_EQ0143.jpg','2026-05-16 16:24:49','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​'),(8,'2026-05-16 08:24:49','8888888888','EQ015','旋转蒸发仪','分离设备','RE-52AA','upload/maintenancerecord_EQ0151.jpg,upload/maintenancerecord_EQ0152.jpg,upload/maintenancerecord_EQ0153.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​');
/*!40000 ALTER TABLE `maintenancerecord` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `news`
--

DROP TABLE IF EXISTS `news`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `news` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `title` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `introduction` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `picture` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '图片',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `name` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '发布人',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='通知公告';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `news`
--

LOCK TABLES `news` WRITE;
/*!40000 ALTER TABLE `news` DISABLE KEYS */;
INSERT INTO `news` VALUES (1,'2026-05-16 08:24:50','实验室研究生在国际期刊发表高水平论文','展现我校研究生科研实力','upload/news_picture1.jpg','我校实验室[研究生姓名]以第一作者身份在国际知名期刊《[期刊名称]》发表高水平论文。论文围绕[研究主题]展开深入研究，提出新理论与方法，得到国际同行高度认可，彰显我校研究生扎实科研能力与创新精神','研究生导师陈教授','upload/news_headportrait1.jpg'),(2,'2026-05-16 08:24:50','实验室开展科研数据管理培训','规范科研数据管理提升数据质量','upload/news_picture2.jpg','为加强科研数据管理，确保数据安全与质量，我校实验室开展科研数据管理培训。培训内容包括数据采集、存储、备份、共享等方面规范与技术，帮助科研人员提升数据管理能力','实验室数据管理员许老师','upload/news_headportrait2.jpg'),(3,'2026-05-16 08:24:50','我校实验室参与国际科研合作项目','提升国际科研影响力','upload/news_picture3.jpg','我校实验室正式参与一项国际科研合作项目，该项目由多个国家科研团队共同发起，聚焦[全球性科研问题]。我校实验室将负责[具体研究任务]，通过与国际顶尖科研团队合作，提升我校在国际科研领域的影响力与话语权','项目负责人吴博士','upload/news_headportrait3.jpg'),(4,'2026-05-16 08:24:50','实验室举办仪器操作技能竞赛','激发科研人员学习热情','upload/news_picture4.jpg','为提高实验室科研人员仪器操作技能，营造良好学习氛围，我校实验室举办仪器操作技能竞赛。竞赛设置多个项目，涵盖常见科研仪器操作。参赛人员积极准备，通过竞赛交流经验，提升操作水平','实验室副主任周峰','upload/news_headportrait4.jpg'),(5,'2026-05-16 08:24:50','实验室举办开放日活动','向社会公众展示科研魅力','upload/news_picture5.jpg','为普及科学知识，提升公众对科研工作认知，我校实验室举办开放日活动。活动吸引众多市民、学生参与，通过实地参观、实验演示、科普讲座等形式，让参观者了解实验室研究内容、科研成果及重要意义','实验室科普专员孙悦','upload/news_headportrait5.jpg'),(6,'2026-05-16 08:24:50','实验室安全培训顺利举行','提升实验室人员安全意识与操作规范','upload/news_picture6.jpg','为加强实验室安全管理，保障师生人身及财产安全，我校实验室于[培训日期]开展安全培训。培训内容涵盖实验室常见安全隐患、危险化学品使用规范、应急处理措施等。通过理论讲解与实际操作相结合的方式，让参与者深刻认识安全重要性，提升安全操作技能','实验室安全员王丽','upload/news_headportrait6.jpg'),(7,'2026-05-16 08:24:50','我校实验室获批国家级重点项目','我校实验室成功获批国家级重点项目，标志科研实力提升','upload/news_picture7.jpg','近日，经国家相关部门严格评审，我校[实验室名称]凭借在[研究领域]的突出成果，成功获批国家级重点项目。此项目将获专项资金支持，预计在未来[X]年开展深入研究，有望取得突破性成果，提升我校在该领域的国际影响力','实验室主任李华','upload/news_headportrait7.jpg'),(8,'2026-05-16 08:24:50','我校实验室参加全国学术会议并作报告','展示科研成果提升学术影响力','upload/news_picture8.jpg','我校实验室代表参加全国[学术会议名称]，并在会上作主题报告。报告介绍我校实验室在[研究领域]的最新成果，引起与会专家学者广泛关注与讨论，提升我校在该领域学术影响力','参会代表马博士','upload/news_headportrait8.jpg');
/*!40000 ALTER TABLE `news` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `popupremind`
--

DROP TABLE IF EXISTS `popupremind`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `popupremind` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '发布人id',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '角色',
  `title` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '个人' COMMENT '类型',
  `brief` longtext COLLATE utf8mb4_unicode_ci COMMENT '简介',
  `content` longtext COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '内容',
  `remindtime` datetime DEFAULT NULL COMMENT '提醒时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='弹窗提醒';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `popupremind`
--

LOCK TABLES `popupremind` WRITE;
/*!40000 ALTER TABLE `popupremind` DISABLE KEYS */;
INSERT INTO `popupremind` VALUES (1,'2026-05-16 08:24:50',1,'角色1','标题1','个人','简介1','内容1','2026-05-16 16:24:50'),(2,'2026-05-16 08:24:50',2,'角色2','标题2','个人','简介2','内容2','2026-05-16 16:24:50'),(3,'2026-05-16 08:24:50',3,'角色3','标题3','个人','简介3','内容3','2026-05-16 16:24:50'),(4,'2026-05-16 08:24:50',4,'角色4','标题4','个人','简介4','内容4','2026-05-16 16:24:50'),(5,'2026-05-16 08:24:50',5,'角色5','标题5','个人','简介5','内容5','2026-05-16 16:24:50'),(6,'2026-05-16 08:24:50',6,'角色6','标题6','个人','简介6','内容6','2026-05-16 16:24:50'),(7,'2026-05-16 08:24:50',7,'角色7','标题7','个人','简介7','内容7','2026-05-16 16:24:50'),(8,'2026-05-16 08:24:50',8,'角色8','标题8','个人','简介8','内容8','2026-05-16 16:24:50');
/*!40000 ALTER TABLE `popupremind` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `potentialsafetyhazard`
--

DROP TABLE IF EXISTS `potentialsafetyhazard`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `potentialsafetyhazard` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `reservationnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '预约编号',
  `num` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '编号',
  `laboratoryname` varchar(32) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室名称',
  `laboratorytype` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '实验室类型',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `laboratorylocation` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '实验室位置',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生姓名',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `appointmentdate` date DEFAULT NULL COMMENT '预约日期',
  `reportingtime` datetime DEFAULT NULL COMMENT '上报时间',
  `potentialsafetyhazard` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '安全隐患',
  `reallifephoto` longtext COLLATE utf8mb4_unicode_ci COMMENT '实拍照片',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '回复内容',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='安全隐患';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `potentialsafetyhazard`
--

LOCK TABLES `potentialsafetyhazard` WRITE;
/*!40000 ALTER TABLE `potentialsafetyhazard` DISABLE KEYS */;
INSERT INTO `potentialsafetyhazard` VALUES (1,'2026-05-16 08:24:49','预约编号1','4002','航空实验室','应用研究','护理学院','航空楼5层','001','吴磊','15267890123','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_航空实验室1.jpg,upload/potentialsafetyhazard_航空实验室2.jpg,upload/potentialsafetyhazard_航空实验室3.jpg',''),(2,'2026-05-16 08:24:49','预约编号2','4004','光学实验室','应用研究','音乐学院','光学楼3层','005','胡宇','13987654321','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_光学实验室1.jpg,upload/potentialsafetyhazard_光学实验室2.jpg,upload/potentialsafetyhazard_光学实验室3.jpg',''),(3,'2026-05-16 08:24:49','预约编号3','4001','材料测试室','应用研究','艺术学院','工程楼2层','006','林小雨','15178901234','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_材料测试室1.jpg,upload/potentialsafetyhazard_材料测试室2.jpg,upload/potentialsafetyhazard_材料测试室3.jpg',''),(4,'2026-05-16 08:24:49','预约编号4','4008','医学影像室','应用研究','美术学院','科研楼4层','003','王强','13678901234','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_医学影像室1.jpg,upload/potentialsafetyhazard_医学影像室2.jpg,upload/potentialsafetyhazard_医学影像室3.jpg',''),(5,'2026-05-16 08:24:49','预约编号5','4005','能源实验室','基础研究','历史学院','能源楼3层','002','杨洁','13276543210','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_能源实验室1.jpg,upload/potentialsafetyhazard_能源实验室2.jpg,upload/potentialsafetyhazard_能源实验室3.jpg',''),(6,'2026-05-16 08:24:49','预约编号6','4003','力学实验室','应用研究','新闻与传播学院','机械楼3层','004','张嘉怡','13290123456','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_力学实验室1.jpg,upload/potentialsafetyhazard_力学实验室2.jpg,upload/potentialsafetyhazard_力学实验室3.jpg',''),(7,'2026-05-16 08:24:49','预约编号7','4006','电子测试室','检测服务','教育学院','电信楼5层','007','郑晓琳','13890123456','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_电子测试室1.jpg,upload/potentialsafetyhazard_电子测试室2.jpg,upload/potentialsafetyhazard_电子测试室3.jpg',''),(8,'2026-05-16 08:24:49','预约编号8','4007','微生物室','应用研究','管理学院','生物楼1层','008','高雪','13189012345','2026-05-16','2026-05-16 16:24:49','未处理','upload/potentialsafetyhazard_微生物室1.jpg,upload/potentialsafetyhazard_微生物室2.jpg,upload/potentialsafetyhazard_微生物室3.jpg','');
/*!40000 ALTER TABLE `potentialsafetyhazard` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `scrapapplication`
--

DROP TABLE IF EXISTS `scrapapplication`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `scrapapplication` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `scrapnumber` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '报废编号',
  `equipmentnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备编号',
  `devicename` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备名称',
  `quantity` int(11) DEFAULT NULL COMMENT '报废数量',
  `equipmentclassification` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '设备分类',
  `model` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '型号',
  `cover` longtext COLLATE utf8mb4_unicode_ci COMMENT '封面',
  `scraptime` datetime DEFAULT NULL COMMENT '报废时间',
  `scrapdescription` longtext COLLATE utf8mb4_unicode_ci COMMENT '报废说明',
  `teacheraccount` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '教师账号',
  `studentid` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '学生学号',
  `sfsh` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '待审核' COMMENT '是否审核',
  `shhf` longtext COLLATE utf8mb4_unicode_ci COMMENT '审核回复',
  PRIMARY KEY (`id`),
  UNIQUE KEY `scrapnumber` (`scrapnumber`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='报废申请';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `scrapapplication`
--

LOCK TABLES `scrapapplication` WRITE;
/*!40000 ALTER TABLE `scrapapplication` DISABLE KEYS */;
INSERT INTO `scrapapplication` VALUES (1,'2026-05-16 08:24:49','1111111111','EQ020','激光粒度仪',24,'颗粒分析设备','Mastersizer3000','upload/scrapapplication_EQ0201.jpg,upload/scrapapplication_EQ0202.jpg,upload/scrapapplication_EQ0203.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您可以对现有文字进行修改，包括删除多余文字、替换不合适的表述等；插入图片时，既可以从本地选择图片上传，图片插入后会直接展示在编辑框中，完成操作后点击空白区域即可保存。','001','001','是',''),(2,'2026-05-16 08:24:49','2222222222','EQ011','磁力搅拌器',44,'搅拌设备','RHbasic','upload/scrapapplication_EQ0111.jpg,upload/scrapapplication_EQ0112.jpg,upload/scrapapplication_EQ0113.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您能轻松对框内文字进行修改，像更正错误文字、调整文字内容等都能实现；插入图片的话，点击工具栏上的图片按钮，选择要插入的图片，图片就会在编辑框中展示，支持随时再次编辑。','005','005','是',''),(3,'2026-05-16 08:24:49','3333333333','EQ007','高速离心机',68,'分离设备','H1650-W','upload/scrapapplication_EQ0071.jpg,upload/scrapapplication_EQ0072.jpg,upload/scrapapplication_EQ0073.jpg','2026-05-16 16:24:49','您看到的编辑框内默认提示可作为创作起点，支持对现有内容进行全面修改，包括删除冗余文字、替换表述方式等；插入图片时，既可以从本地上传，也能粘贴网络图片地址，图片插入后会直接在文本中展示，完成后点击空白处即可保存设置。​','006','006','是',''),(4,'2026-05-16 08:24:49','4444444444','EQ010','pH计',55,'分析仪器','HQ40d','upload/scrapapplication_EQ0101.jpg,upload/scrapapplication_EQ0102.jpg,upload/scrapapplication_EQ0103.jpg','2026-05-16 16:24:49','此编辑框内的默认内容为可编辑状态，您可对文字进行修改，比如调整语句顺序、更换文字内容等；插入图片时，支持上传图片，上传后图片会直接在编辑框中展示，也能一键删除不需要的图片。','003','003','是',''),(5,'2026-05-16 08:24:49','5555555555','EQ008','生物安全柜',72,'防护设备','A2-4B1','upload/scrapapplication_EQ0081.jpg,upload/scrapapplication_EQ0082.jpg,upload/scrapapplication_EQ0083.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作提示，您可对文字进行各类修改，比如调整语句先后顺序、更换文字内容等；插入图片时，支持同时上传多张图片，上传完成后图片会直接在编辑框中展示，不需要的图片可以一键删除。','002','002','是',''),(6,'2026-05-16 08:24:49','6666666666','EQ006','恒温培养箱',58,'温控设备','DHP-9052','upload/scrapapplication_EQ0061.jpg,upload/scrapapplication_EQ0062.jpg,upload/scrapapplication_EQ0063.jpg','2026-05-16 16:24:49','编辑框中的默认提示允许您进行文字修改操作，像更正错别字、调整文字内容等都能轻松完成；插入图片的话，点击工具栏中的图片按钮，选择图片后即可在编辑框中展示，所有修改实时可见且支持随时编辑。​\n','004','004','是',''),(7,'2026-05-16 08:24:49','7777777777','EQ014','酶标仪',92,'免疫检测设备','RT-6100','upload/scrapapplication_EQ0141.jpg,upload/scrapapplication_EQ0142.jpg,upload/scrapapplication_EQ0143.jpg','2026-05-16 16:24:49','此编辑框内已详情的内容，您可以直接对现有文字进行修改，无论是调整文字内容、更正表述还是增减文字数量都能实现；若需插入图片，只需点击上方工具栏的图片图标，选择本地文件或输入图片链接即可插入展示，所有操作完成后提交后系统会保存您的修改。​','007','007','是',''),(8,'2026-05-16 08:24:49','8888888888','EQ015','旋转蒸发仪',46,'分离设备','RE-52AA','upload/scrapapplication_EQ0151.jpg,upload/scrapapplication_EQ0152.jpg,upload/scrapapplication_EQ0153.jpg','2026-05-16 16:24:49','此处文本编辑框是内容详细的操作，您可以对框内现有的文字进行任意修改，无论是修改具体内容、调整语句逻辑还是增删文字都没问题；若要插入图片，点击上方工具栏的图片标识，选择本地图片文件，就能将图片插入并展示出来，所有操作都进行保存。​','008','008','是','');
/*!40000 ALTER TABLE `scrapapplication` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `storeup`
--

DROP TABLE IF EXISTS `storeup`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `storeup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `refid` bigint(20) DEFAULT NULL COMMENT '外键id',
  `tablename` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '表名',
  `name` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `picture` longtext COLLATE utf8mb4_unicode_ci COMMENT '图片',
  `type` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '1' COMMENT '类型',
  `inteltype` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '推荐类型',
  `remark` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='收藏表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `storeup`
--

LOCK TABLES `storeup` WRITE;
/*!40000 ALTER TABLE `storeup` DISABLE KEYS */;
/*!40000 ALTER TABLE `storeup` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student`
--

DROP TABLE IF EXISTS `student`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `student` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `studentid` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生学号',
  `studentname` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '学生姓名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `gender` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `mobilephonenumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  PRIMARY KEY (`id`),
  UNIQUE KEY `studentid` (`studentid`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='学生';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student`
--

LOCK TABLES `student` WRITE;
/*!40000 ALTER TABLE `student` DISABLE KEYS */;
INSERT INTO `student` VALUES (11,'2026-05-16 08:24:49','001','吴磊','123456','女','15267890123','upload/student_headportrait1.jpg','护理学院'),(12,'2026-05-16 08:24:49','005','胡宇','123456','男','13987654321','upload/student_headportrait2.jpg','音乐学院'),(13,'2026-05-16 08:24:49','006','林小雨','123456','男','15178901234','upload/student_headportrait3.jpg','艺术学院'),(14,'2026-05-16 08:24:49','003','王强','123456','男','13678901234','upload/student_headportrait4.jpg','美术学院'),(15,'2026-05-16 08:24:49','002','杨洁','123456','女','13276543210','upload/student_headportrait5.jpg','历史学院'),(16,'2026-05-16 08:24:49','004','张嘉怡','123456','男','13290123456','upload/student_headportrait6.jpg','新闻与传播学院'),(17,'2026-05-16 08:24:49','007','郑晓琳','123456','男','13890123456','upload/student_headportrait7.jpg','教育学院'),(18,'2026-05-16 08:24:49','008','高雪','123456','女','13189012345','upload/student_headportrait8.jpg','管理学院');
/*!40000 ALTER TABLE `student` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `syslog`
--

DROP TABLE IF EXISTS `syslog`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `syslog` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `operation` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户操作',
  `method` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '请求方法',
  `params` longtext COLLATE utf8mb4_unicode_ci COMMENT '请求参数',
  `time` bigint(20) DEFAULT NULL COMMENT '请求时长(毫秒)',
  `ip` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT 'IP地址',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='系统日志';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `syslog`
--

LOCK TABLES `syslog` WRITE;
/*!40000 ALTER TABLE `syslog` DISABLE KEYS */;
/*!40000 ALTER TABLE `syslog` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `teacher`
--

DROP TABLE IF EXISTS `teacher`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `teacher` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `teacheraccount` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教师账号',
  `teachersname` varchar(16) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '教师姓名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `gender` varchar(16) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '性别',
  `contactnumber` varchar(32) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '联系电话',
  `headportrait` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  `department` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '院系',
  `specialization` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '专业方向',
  PRIMARY KEY (`id`),
  UNIQUE KEY `teacheraccount` (`teacheraccount`)
) ENGINE=InnoDB AUTO_INCREMENT=29 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='教师';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `teacher`
--

LOCK TABLES `teacher` WRITE;
/*!40000 ALTER TABLE `teacher` DISABLE KEYS */;
INSERT INTO `teacher` VALUES (21,'2026-05-16 08:24:49','001','吴磊','123456','女','15267890123','upload/teacher_headportrait1.jpg','护理学院','专业方向1'),(22,'2026-05-16 08:24:49','005','胡宇','123456','男','13987654321','upload/teacher_headportrait2.jpg','音乐学院','专业方向2'),(23,'2026-05-16 08:24:49','006','林小雨','123456','男','15178901234','upload/teacher_headportrait3.jpg','艺术学院','专业方向3'),(24,'2026-05-16 08:24:49','003','王强','123456','男','13678901234','upload/teacher_headportrait4.jpg','美术学院','专业方向4'),(25,'2026-05-16 08:24:49','002','杨洁','123456','女','13276543210','upload/teacher_headportrait5.jpg','历史学院','专业方向5'),(26,'2026-05-16 08:24:49','004','张嘉怡','123456','男','13290123456','upload/teacher_headportrait6.jpg','新闻与传播学院','专业方向6'),(27,'2026-05-16 08:24:49','007','郑晓琳','123456','男','13890123456','upload/teacher_headportrait7.jpg','教育学院','专业方向7'),(28,'2026-05-16 08:24:49','008','高雪','123456','女','13189012345','upload/teacher_headportrait8.jpg','管理学院','专业方向8');
/*!40000 ALTER TABLE `teacher` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `token`
--

DROP TABLE IF EXISTS `token`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `token` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `userid` bigint(20) NOT NULL COMMENT '用户id',
  `username` varchar(100) NOT NULL COMMENT '用户名',
  `tablename` varchar(100) DEFAULT NULL COMMENT '表名',
  `role` varchar(100) DEFAULT NULL COMMENT '角色',
  `token` varchar(500) NOT NULL COMMENT '密码',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '新增时间',
  `expiratedtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '过期时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='token表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `token`
--

LOCK TABLES `token` WRITE;
/*!40000 ALTER TABLE `token` DISABLE KEYS */;
INSERT INTO `token` VALUES (1,1,'admin','users','管理员','8uk3xup5zdvd0h1d8xle147caf95s5fa','2026-05-16 08:27:16','2026-05-16 09:27:17'),(2,11,'001','student','student','furzlxu8c7o4mu8txgozpxl2njh24gjb','2026-05-18 02:50:23','2026-05-18 03:50:23');
/*!40000 ALTER TABLE `token` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `users` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `addtime` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `username` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(200) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `role` varchar(200) COLLATE utf8mb4_unicode_ci DEFAULT '管理员' COMMENT '角色',
  `image` longtext COLLATE utf8mb4_unicode_ci COMMENT '头像',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'2026-05-16 08:24:50','admin','admin','管理员','upload/image1.jpg');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-05-18 14:20:15
