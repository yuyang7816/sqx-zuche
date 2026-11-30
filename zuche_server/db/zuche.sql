/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80409
 Source Host           : localhost:3306
 Source Schema         : zuche

 Target Server Type    : MySQL
 Target Server Version : 80409
 File Encoding         : 65001

 Date: 10/11/2026 16:15:38
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for app
-- ----------------------------
DROP TABLE IF EXISTS `app`;
CREATE TABLE `app`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `android_wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `create_at` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `des` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `ios_version` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `ios_wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `method` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `version` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  `wgt_url` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'app升级' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of app
-- ----------------------------

-- ----------------------------
-- Table structure for banner
-- ----------------------------
DROP TABLE IF EXISTS `banner`;
CREATE TABLE `banner`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '名称',
  `image_url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片地址',
  `classify` int(0) NULL DEFAULT NULL COMMENT '分类1banner图 2金刚区分类',
  `url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '跳转地址 ',
  `sort` int(0) NULL DEFAULT NULL COMMENT '顺序',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '描述',
  `state` int(0) NULL DEFAULT NULL COMMENT '状态1正常 2隐藏',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = 'banner' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of banner
-- ----------------------------
INSERT INTO `banner` VALUES (1, '轮播1', 'https://tu.mianyazuju.com/2026/04/23/80c5f2ac-90bd-4f75-bfdb-1041e6b836a5.png', 1, NULL, 1, NULL, 1, '2025-08-19 10:35:25', '2026-04-23 16:17:59');
INSERT INTO `banner` VALUES (3, '租车保障', 'https://tu.mianyazuju.com/2026/04/23/73ae3840-03b6-47ff-9c99-6048050b6800.png', 3, '/my/useCarRule/useCarRule', 2, '用车规则/保障说明', 1, '2026-04-23 10:26:48', '2026-04-23 16:18:41');
INSERT INTO `banner` VALUES (4, '新人指南', 'https://tu.mianyazuju.com/2026/04/23/310418e4-81c1-45af-8692-1c379e505b87.png', 3, '/my/useCarRule/useCarRule', 3, '新人租车指南', 1, '2026-04-23 10:27:05', '2026-04-23 16:18:31');
INSERT INTO `banner` VALUES (5, '邀请海报', 'https://tu.mianyazuju.com/2026/07/27/f9cd9596-b5c7-4078-833c-ea5efc515359.png', 4, NULL, NULL, NULL, 1, '2026-07-27 15:03:18', NULL);
INSERT INTO `banner` VALUES (6, '周三租车日', '', 3, '/subpackage/coupon/coupon', 1, '优惠券活动页', 2, '2026-08-03 18:05:19', '2026-08-03 18:05:19');

-- ----------------------------
-- Table structure for car_brand
-- ----------------------------
DROP TABLE IF EXISTS `car_brand`;
CREATE TABLE `car_brand`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `brand_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '品牌名称',
  `brand_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '品牌Logo',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7417 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆品牌' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_brand
-- ----------------------------
INSERT INTO `car_brand` VALUES (6782, '阿维塔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158090.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6783, 'Arash', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148149.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6784, 'Agile Automotive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148148.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6785, 'ALPINA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33702.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6786, 'Aria', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147483.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6787, 'ATS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147482.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6788, 'ABT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47641.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6789, 'Alef', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171596.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6790, 'AIM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172228.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6791, '阿尔卑斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172229.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6792, '埃安', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42109.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6793, 'Apollo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140500.png?v=2020-11-06 21:13:00', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6794, 'Atlis', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140499.png?v=2020-11-03 18:30:25', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6795, '爱驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45673.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6796, 'AEV ROBOTICS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148147.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6797, 'AC Schnitzer', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47642.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6798, 'APEX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128954.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6799, 'Ariel', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148150.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6800, 'AKXY2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167418.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6801, 'AUXUN傲旋', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158089.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6802, 'AITO', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164451.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6803, '安徽猎豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164452.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6804, 'Alpine', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164453.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6805, 'AURA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164454.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6806, 'Abarth', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164455.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6807, 'AZNOM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164456.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6808, 'AEHRA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165482.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6809, 'Alpha Motor', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166914.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6810, 'ARMADILLO', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148154.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6811, '安凯客车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148153.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6812, 'Aviar', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148152.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6813, 'Aurus', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148151.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6814, '阿尔特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167415.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6815, 'AFEELA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167416.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6816, 'ASKA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167417.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6817, '艾康尼克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48263.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6818, 'Aspark', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67118.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6819, '奥迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/1.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6820, '阿斯顿·马丁', 'http://pic1.jisuapi.cn/car/static/images/logo/300/2.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6821, '阿尔法·罗密欧', 'http://pic1.jisuapi.cn/car/static/images/logo/300/3.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6822, '北京汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/16.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6823, '保时捷', 'http://pic1.jisuapi.cn/car/static/images/logo/300/15.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6824, '北汽幻速', 'http://pic1.jisuapi.cn/car/static/images/logo/300/14.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6825, '标致', 'http://pic1.jisuapi.cn/car/static/images/logo/300/13.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6826, '霸王龙', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166122.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6827, 'Bowler', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148155.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6828, '北汽泰普', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158091.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6829, '北京', 'http://pic1.jisuapi.cn/car/static/images/logo/300/18.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6830, '北汽威旺', 'http://pic1.jisuapi.cn/car/static/images/logo/300/19.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6831, '北汽制造', 'http://pic1.jisuapi.cn/car/static/images/logo/300/20.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6832, '宾利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/21.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6833, 'Bertone', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167419.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6834, 'Bizzarrini', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167420.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6835, '宝骐汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148156.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6836, '宝骏', 'http://pic1.jisuapi.cn/car/static/images/logo/300/12.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6837, '保斐利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148157.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6838, 'BeyonCa', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166123.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6839, '本田', 'http://pic1.jisuapi.cn/car/static/images/logo/300/7.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6840, '别克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/8.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6841, '奔驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/9.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6842, '宝马', 'http://pic1.jisuapi.cn/car/static/images/logo/300/10.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6843, '比亚迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/11.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6844, '百智新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164457.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6845, 'Bremach', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164458.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6846, 'BAO', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164459.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6847, '百度Apollo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164460.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6848, '北汽黑豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148160.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6849, '博世', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148159.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6850, '比克汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148158.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6851, '布加迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/22.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6852, '比速汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33691.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6853, '博速', 'http://pic1.jisuapi.cn/car/static/images/logo/300/23.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6854, '北汽昌河', 'http://pic1.jisuapi.cn/car/static/images/logo/300/31.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6855, '奔腾', 'http://pic1.jisuapi.cn/car/static/images/logo/300/17.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6856, 'Bollinger Motors', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67119.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6857, '博郡汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48264.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6858, '宾尼法利纳', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128193.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6859, '北奔重卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141912.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6860, 'Brabham', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141182.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6861, '奔驰卡车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141181.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6862, '铂驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39998.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6863, '北京清行', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49281.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6864, '拜腾', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47643.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6865, 'BAC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128490.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6866, '北汽瑞翔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145624.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6867, '宝腾', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65632.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6868, '北汽重卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168434.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6869, '宝雅', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168433.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6870, '巴菲特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169984.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6871, '北汽新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/25.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6872, '北汽雷驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169985.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6873, '比德文汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65631.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6874, '宝沃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/24.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6875, '北汽道达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39989.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6876, 'Caterham', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128301.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6877, '乘龙汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139345.png?v=2020-09-22 13:36:13', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6878, '车驰汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49282.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6879, 'Czinger', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128194.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6880, '创维汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129698.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6881, '长安凯程', 'http://pic1.jisuapi.cn/car/static/images/logo/300/638.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6882, 'Cupra', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66529.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6883, '长江EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39992.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6884, '长安跨越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39991.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6885, 'Corbellati', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148162.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6886, '昶洧', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148163.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6887, '车和家', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148164.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6888, '长安启源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169987.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6889, 'Canoo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141913.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6890, '橙仕', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142726.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6891, 'CANDELA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169988.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6892, '曹操', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169082.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6893, '采埃孚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167421.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6894, '超境汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169986.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6895, 'Continental', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164462.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6896, '长安', 'http://pic1.jisuapi.cn/car/static/images/logo/300/28.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6897, 'Charge Cars', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165483.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6898, '成功汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/34.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6899, 'Conquest', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148161.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6900, '长城', 'http://pic1.jisuapi.cn/car/static/images/logo/300/30.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6901, '长安欧尚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/29.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6902, '道奇', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6903, '滴滴', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169989.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6904, 'Drako', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143343.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6905, '东风轻型车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143342.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6906, 'Donkervoort', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132323.png?v=2020-07-30 11:09:56', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6907, '东风风行', 'http://pic1.jisuapi.cn/car/static/images/logo/300/37.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6908, '东风御风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167423.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6909, '东风氢舟', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167422.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6910, '东风纳米', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141914.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6911, '大力牛魔王', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166915.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6912, '电咖', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42108.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6913, '东风奕派', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172230.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6914, '大乘汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45674.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6915, '大发', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66530.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6916, '大众', 'http://pic1.jisuapi.cn/car/static/images/logo/300/36.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6917, '大运', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128166.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6918, '东风风神', 'http://pic1.jisuapi.cn/car/static/images/logo/300/38.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6919, '东南', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6920, '东风风光', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6921, 'DS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6922, '达契亚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128491.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6923, '东风小康', 'http://pic1.jisuapi.cn/car/static/images/logo/300/43.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6924, '东风风度', 'http://pic1.jisuapi.cn/car/static/images/logo/300/46.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6925, '东风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6926, '东风商用车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139346.png?v=2020-09-22 13:23:47', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6927, '东风·瑞泰特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45676.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6928, '东风富康', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45675.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6929, 'DeLorean', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164712.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6930, 'De Tomaso', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148169.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6931, '大迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148171.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6932, 'Dianchè', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148170.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6933, 'DMC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148166.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6934, 'Datsun', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148165.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6935, '电动屋', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164463.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6936, 'dÄHLer', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148167.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6937, 'DEUS Automobiles', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164464.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6938, 'DAVID BROWN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148168.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6939, 'Delage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164465.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6940, 'E.Go', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166124.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6941, 'E-Legend', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164466.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6942, 'EdisonFuture', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158092.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6943, 'Elemental', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147485.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6944, 'Elektron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147484.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6945, 'Electra Meccanica', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166916.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6946, 'Fox e-mobility', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148174.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6947, '丰田', 'http://pic1.jisuapi.cn/car/static/images/logo/300/51.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6948, 'FOXTRON', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148173.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6949, 'FM Auto', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148172.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6950, '福特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/52.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6951, '福田', 'http://pic1.jisuapi.cn/car/static/images/logo/300/53.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6952, 'Fresco', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148175.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6953, '福迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/56.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6954, '菲亚特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/55.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6955, '弗那萨利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148176.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6956, '飞碟汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140097.png?v=2020-10-12 18:11:30', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6957, '飞凡汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140331.png?v=2020-11-11 14:28:50', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6958, 'Frangivento', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143344.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6959, '方程豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168435.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6960, '法诺新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147486.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6961, 'Faraday Future', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39993.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6962, '法拉利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/54.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6963, 'Fisker', 'http://pic1.jisuapi.cn/car/static/images/logo/300/127668.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6964, '丰田纺织', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144922.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6965, 'GFG Style', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48266.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6966, 'GTA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148187.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6967, '广汽集团', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66531.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6968, '广通客车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148186.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6969, 'Gemballa', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148179.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6970, 'Ginetta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148180.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6971, '国机智骏', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48265.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6972, '谷歌', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148185.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6973, 'NEVS国能汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47644.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6974, 'GLM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148181.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6975, 'Gumpert', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148183.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6976, '格罗夫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48267.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6977, 'GUNTHER WERKS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148184.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6978, '高合HiPhi', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63801.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6979, 'GAZ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148178.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6980, '广汽日野', 'http://pic1.jisuapi.cn/car/static/images/logo/300/70.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6981, '国金汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41348.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6982, 'GMA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143345.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6983, '国新新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164467.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6984, 'G-Power', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148182.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6985, 'GYON', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147487.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6986, '高通', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167425.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6987, '国吉商用车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167424.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6988, '光冈', 'http://pic1.jisuapi.cn/car/static/images/logo/300/68.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6989, '广汽传祺', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6990, '观致', 'http://pic1.jisuapi.cn/car/static/images/logo/300/64.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6991, 'GMC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6992, 'G&B Design', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148177.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6993, '广汽吉奥', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6994, '宏远汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148192.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6995, '华利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148193.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6996, '昊铂', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172231.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6997, 'HURTAN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166917.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6998, '霍顿', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148194.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (6999, 'HOPIUM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166125.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7000, '华梓汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148195.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7001, '华夏领舰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164713.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7002, '华晨新日', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141916.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7003, 'Hyperion', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148189.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7004, 'HOFELE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148188.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7005, '华菱汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141915.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7006, '汉腾汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33694.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7007, 'Hudson', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148190.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7008, '活越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169991.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7009, '毫末智行', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169990.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7010, 'Hennessey', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128492.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7011, '恒驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132730.png?v=2020-08-03 14:35:46', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7012, 'Holon', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167426.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7013, 'Hispano Suiza', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128195.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7014, '恒润汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148191.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7015, '红星汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44709.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7016, '黄海', 'http://pic1.jisuapi.cn/car/static/images/logo/300/76.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7017, '哈飞', 'http://pic1.jisuapi.cn/car/static/images/logo/300/77.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7018, '华颂', 'http://pic1.jisuapi.cn/car/static/images/logo/300/79.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7019, '海格', 'http://pic1.jisuapi.cn/car/static/images/logo/300/81.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7020, '华凯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33695.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7021, '汇众', 'http://pic1.jisuapi.cn/car/static/images/logo/300/82.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7022, '华普', 'http://pic1.jisuapi.cn/car/static/images/logo/300/83.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7023, '合创', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49283.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7024, '恒天', 'http://pic1.jisuapi.cn/car/static/images/logo/300/84.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7025, '华骐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41349.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7026, '悍马', 'http://pic1.jisuapi.cn/car/static/images/logo/300/75.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7027, '哈弗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/71.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7028, '海马', 'http://pic1.jisuapi.cn/car/static/images/logo/300/72.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7029, '华泰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/74.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7030, '红旗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/73.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7031, '汉龙汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63802.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7032, 'Icona', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128196.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7033, 'INKAS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128493.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7034, 'IZERA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148196.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7035, 'INDI', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164468.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7036, 'Inferno', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148199.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7037, 'Italdesign', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148200.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7038, 'IED', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148198.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7039, 'Indigo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167427.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7040, 'iCAR汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169992.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7041, 'INEOS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148197.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7042, '江南汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165484.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7043, '捷途', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42110.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7044, '金琥汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166918.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7045, '金旅', 'http://pic1.jisuapi.cn/car/static/images/logo/300/98.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7046, '九龙', 'http://pic1.jisuapi.cn/car/static/images/logo/300/96.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7047, '金龙', 'http://pic1.jisuapi.cn/car/static/images/logo/300/95.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7048, '金杯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/94.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7049, '江铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/93.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7050, '集度', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164471.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7051, 'Polestar极星', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41911.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7052, '江铃重汽', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142727.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7053, 'Jannarelly', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148203.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7054, '佳跃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148202.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7055, '金冠汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148201.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7056, '金杯新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164469.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7057, '嘉远汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164470.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7058, '江铃集团新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147488.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7059, '吉威新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39994.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7060, '君马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39995.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7061, '奇点汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41212.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7062, 'ARCFOX极狐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41347.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7063, '江淮瑞风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164480.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7064, '捷豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/92.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7065, '极氪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143346.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7066, '吉利汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/89.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7067, '吉利银河', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168436.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7068, '江铃晶马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168437.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7069, 'Jeep', 'http://pic1.jisuapi.cn/car/static/images/logo/300/91.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7070, '吉利几何', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48269.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7071, '江汽集团', 'http://pic1.jisuapi.cn/car/static/images/logo/300/90.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7072, '江淮钇为', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169083.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7073, '捷尼赛思', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66532.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7074, '捷达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47646.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7075, '江铃旅居车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130566.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7076, '江淮汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172232.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7077, '钧天', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47645.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7078, '极石汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171597.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7079, '卡尔森', 'http://pic1.jisuapi.cn/car/static/images/logo/300/110.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7080, '卡升', 'http://pic1.jisuapi.cn/car/static/images/logo/300/213.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7081, '开沃汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49285.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7082, 'KTM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/111.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7083, '克罗斯哈特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168438.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7084, '凯迪拉克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/102.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7085, '克蒂汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143347.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7086, 'Karma', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49284.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7087, '克慕勒', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147489.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7088, '焜驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164472.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7089, '科瑞斯的', 'http://pic1.jisuapi.cn/car/static/images/logo/300/108.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7090, 'Karlmann', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45677.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7091, '凯翼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/105.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7092, 'KHANN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148204.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7093, '科尼赛克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/107.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7094, '开云汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148208.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7095, '克莱斯勒', 'http://pic1.jisuapi.cn/car/static/images/logo/300/104.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7096, 'Kimera', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148205.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7097, '开瑞', 'http://pic1.jisuapi.cn/car/static/images/logo/300/103.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7098, '凯佰赫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148207.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7099, '开利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148206.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7100, '凯马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141917.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7101, '卡威', 'http://pic1.jisuapi.cn/car/static/images/logo/300/106.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7102, '兰博基尼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/119.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7103, '罗夫哈特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49286.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7104, '蓝电', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169084.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7105, 'LUNAZ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147490.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7106, '蓝擎汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169993.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7107, '菱势汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169994.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7108, 'LEVC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63803.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7109, '绿驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148215.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7110, '力帆汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/120.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7111, '龙程汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148214.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7112, '朗世', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148211.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7113, '拉共达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148216.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7114, 'LOCAL MOTORS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148210.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7115, 'LITE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148212.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7116, 'LeSEE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148209.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7117, '拉达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/69278.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7118, '陆地方舟', 'http://pic1.jisuapi.cn/car/static/images/logo/300/127.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7119, '雷丁', 'http://pic1.jisuapi.cn/car/static/images/logo/300/126.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7120, '领志', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148213.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7121, '理念', 'http://pic1.jisuapi.cn/car/static/images/logo/300/125.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7122, '路特斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/124.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7123, '莲花汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/122.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7124, '劳斯莱斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/121.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7125, '莱茵汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164473.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7126, '理想汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45679.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7127, '雷克萨斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/115.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7128, '铃木', 'http://pic1.jisuapi.cn/car/static/images/logo/300/113.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7129, '岚图汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132324.png?v=2020-07-30 10:21:57', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7130, '凌宝汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130327.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7131, '蓝旗亚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128794.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7132, 'LIMGENE凌际', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166920.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7133, '领途汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45678.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7134, ' LIUX ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166919.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7135, '路虎', 'http://pic1.jisuapi.cn/car/static/images/logo/300/114.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7136, '零跑汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44710.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7137, '洛轲智能', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167428.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7138, '陆风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/112.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7139, 'LUMMA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140771.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7140, 'Lordstown Motors', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131877.png?v=2020-06-28 17:07:49', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7141, '联合卡车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141918.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7142, '猎豹汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/116.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7143, 'Lightyear', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164476.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7144, 'LG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164474.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7145, 'Lorinser', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39997.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7146, '林肯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/118.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7147, '罗孚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164475.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7148, '雷诺', 'http://pic1.jisuapi.cn/car/static/images/logo/300/117.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7149, '雷诺三星', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130567.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7150, '雷达汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164477.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7151, 'Lucid', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128197.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7152, '领克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39996.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7153, 'MELKUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148221.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7154, '敏安汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148225.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7155, 'Mazzanti', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148220.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7156, '摩登汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141183.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7157, 'Mole', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148224.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7158, '曼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141184.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7159, 'Michelin米其林', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158093.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7160, 'Meyers Manx', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164715.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7161, '迈迈', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148217.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7162, 'MILITEM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148222.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7163, 'Manhart', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148219.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7164, 'MAGNA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148218.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7165, '迈越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166126.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7166, '马自达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7167, '名爵', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7168, '玛莎拉蒂', 'http://pic1.jisuapi.cn/car/static/images/logo/300/133.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7169, 'MINI', 'http://pic1.jisuapi.cn/car/static/images/logo/300/134.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7170, '迈凯伦', 'http://pic1.jisuapi.cn/car/static/images/logo/300/135.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7171, '迈巴赫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/136.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7172, '摩根', 'http://pic1.jisuapi.cn/car/static/images/logo/300/137.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7173, '美亚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7174, '迈莎锐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63804.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7175, 'Mobilize', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148223.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7176, 'Munro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164716.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7177, '猛士', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164714.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7178, 'Mahindra', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128795.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7179, 'Micro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128302.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7180, 'Moke ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164478.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7181, 'Neuron EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148227.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7182, '哪吒汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48268.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7183, '南骏汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141919.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7184, 'NamX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167429.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7185, '纳智捷', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7186, 'Novitec', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148231.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7187, 'Noble', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148230.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7188, 'Nikola', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148229.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7189, 'NEXT LEVEL', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148228.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7190, 'nanoFLOWCELL', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148226.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7191, 'Naran', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141185.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7192, '欧联', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148232.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7193, '欧宝', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7194, '欧朗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7195, '讴歌', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7196, 'OBBIN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164479.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7197, '欧拉', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45404.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7198, '欧铃汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67382.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7199, '欧尚汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44588.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7200, 'Piëch Automotive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148233.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7201, 'Pogea Racing', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148234.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7202, 'Praga', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166921.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7203, 'Puritalia', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128303.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7204, '朋克汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141920.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7205, '佩奇奥', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128198.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7206, 'Posaidon', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148235.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7207, 'Project Arrow', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166127.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7208, '帕加尼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7209, '庆铃五十铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/152.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7210, '奇鲁汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148236.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7211, '轻橙时代', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158094.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7212, '骐铃汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128494.png', '2026-02-05 10:52:28', '2026-02-05 02:53:42', NULL);
INSERT INTO `car_brand` VALUES (7213, '清源汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48270.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7214, '前途', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7215, '全球鹰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/109.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7216, '前晨汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172233.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7217, '青岛解放', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143348.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7218, '起亚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/149.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7219, '奇瑞', 'http://pic1.jisuapi.cn/car/static/images/logo/300/150.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7220, '启辰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/151.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7221, '乔治·巴顿', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49287.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7222, '奇瑞新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147491.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7223, 'RENOVO', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148238.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7224, 'RAM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148237.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7225, 'Rezvani', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148239.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7226, 'Rinspeed', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148240.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7227, 'Radical', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148241.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7228, '容大智造', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148242.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7229, 'Radford', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164483.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7230, '瑞腾汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164482.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7231, 'Ringbrothers', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164481.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7232, '如虎', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63805.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7233, '瑞驰新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49288.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7234, '睿蓝汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129736.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7235, '锐马克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67375.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7236, 'RIVIAN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/69286.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7237, '瑞弗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169085.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7238, '瑞麒', 'http://pic1.jisuapi.cn/car/static/images/logo/300/156.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7239, '荣威', 'http://pic1.jisuapi.cn/car/static/images/logo/300/155.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7240, '日产', 'http://pic1.jisuapi.cn/car/static/images/logo/300/154.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7241, 'SONY', 'http://pic1.jisuapi.cn/car/static/images/logo/300/127669.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7242, '上汽红岩', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139812.png?v=2020-09-27 10:31:28', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7243, 'Sono Motors', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148247.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7244, '上汽集团', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147492.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7245, 'Spyros Panopoulos', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147493.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7246, '深蓝汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164461.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7247, 'SWM斯威汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33697.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7248, '深向', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169995.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7249, '沙龙汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158095.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7250, 'SVE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164484.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7251, 'STI', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164485.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7252, '思铭', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48272.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7253, '陕汽轻卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141187.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7254, '斯堪尼亚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141188.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7255, 'SCOUT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166922.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7256, '三一集团', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140041.png?v=2020-10-08 14:17:26', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7257, '首望', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148254.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7258, '陕汽重卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139347.png?v=2020-09-23 10:58:10', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7259, '陕汽商用车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139348.png?v=2020-09-23 12:01:12', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7260, 'SONGSAN MOTORS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139349.png?v=2020-09-23 16:48:35', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7261, '时风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141186.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7262, '上汽轻卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138993.png?v=2020-09-11 09:54:17', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7263, '速达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131425.png?v=2020-08-28 19:47:30', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7264, '盛唐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167430.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7265, '思皓', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44282.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7266, 'SERES赛力斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48271.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7267, 'SSC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128199.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7268, 'Singer', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164486.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7269, '斯太尔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148256.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7270, '双环', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7271, '萨博', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7272, '陕汽通家', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7273, 'Share2Drive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148244.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7274, 'SPIRRA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148248.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7275, 'Spofec', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148249.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7276, '上海', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148250.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7277, '上喆', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148251.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7278, '申龙客车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148252.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7279, '神州', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148253.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7280, '山姆', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7281, '斯达泰克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148255.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7282, '世爵', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7283, 'SIN CARS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148246.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7284, 'SHELBY', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148245.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7285, '斯柯达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/157.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7286, '三菱', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7287, '斯巴鲁', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7288, '上汽大通MAXUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7289, '双龙', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7290, 'smart', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7291, 'Scion', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148243.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7292, '赛麟', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7293, '泰卡特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164489.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7294, 'TOGG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147494.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7295, 'Troller', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128200.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7296, '特斯拉', 'http://pic1.jisuapi.cn/car/static/images/logo/300/173.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7297, '腾势', 'http://pic1.jisuapi.cn/car/static/images/logo/300/175.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7298, '坦克', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144924.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7299, '途柚汽车 ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164487.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7300, '天地良心汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164490.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7301, '拓锐斯特 ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167431.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7302, '泰克鲁斯·腾风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147495.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7303, 'Theon Design', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147496.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7304, 'Telo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171598.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7305, '塔塔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/69287.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7306, 'THOR', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164488.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7307, '天际汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45681.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7308, 'TECHART', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147503.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7309, 'Touring Superleggera', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147502.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7310, 'TVR', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147501.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7311, 'TOROIDION', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147500.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7312, 'Triton', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147497.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7313, 'Tramontana', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147498.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7314, 'TopCar', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147499.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7315, 'Uniti', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148257.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7316, 'Ultima', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147504.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7317, 'Ugur Sahin Design', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158096.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7318, 'Vinfast', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67120.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7319, 'VANTAS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128201.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7320, 'Venturi', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147508.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7321, 'VLF Automotive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147507.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7322, 'Vanwall', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167432.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7323, 'Vega Innovations', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128202.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7324, 'Vanda Electric', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147505.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7325, 'VIRITECH', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147506.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7326, '威马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42111.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7327, '沃克斯豪尔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63806.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7328, 'W Motors', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148258.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7329, '沃尔沃卡车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141189.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7330, '潍柴欧睿', 'http://pic1.jisuapi.cn/car/static/images/logo/300/185.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7331, '威兹曼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/184.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7332, '威麟', 'http://pic1.jisuapi.cn/car/static/images/logo/300/183.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7333, '潍柴英致', 'http://pic1.jisuapi.cn/car/static/images/logo/300/182.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7334, '五十铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/181.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7335, '沃尔沃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/180.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7336, '未奥汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168439.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7337, '瓦滋', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128334.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7338, '五菱汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/179.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7339, '蔚来', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33699.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7340, 'WayRay', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164491.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7341, '万象汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164493.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7342, '伟昊汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164492.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7343, 'WALD', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148259.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7344, '魏牌', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33698.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7345, '雪佛兰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/188.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7346, '现代', 'http://pic1.jisuapi.cn/car/static/images/logo/300/187.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7347, 'AM晓奥汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148260.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7348, '小虎', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147509.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7349, '西雅特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/192.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7350, '星客特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/190.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7351, '雪铁龙', 'http://pic1.jisuapi.cn/car/static/images/logo/300/189.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7352, '小鹏汇天', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148262.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7353, '星途', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45682.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7354, '新吉奥', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158098.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7355, '现代摩比斯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158097.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7356, '小猬汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148261.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7357, '徐工汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141921.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7358, '小鹏', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42112.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7359, '新龙马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/57.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7360, '小跑车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167433.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7361, '新宝骏', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66533.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7362, 'SRM鑫源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49289.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7363, '新特汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45405.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7364, '小米汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167434.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7365, '雅升汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148264.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7366, '云度', 'http://pic1.jisuapi.cn/car/static/images/logo/300/39999.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7367, '野马新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167435.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7368, '游侠', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148266.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7369, '远程', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63807.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7370, '御捷', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148267.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7371, '一汽富维', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167436.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7372, 'IMSA英飒', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144923.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7373, '怡亚通', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169086.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7374, '一汽', 'http://pic1.jisuapi.cn/car/static/images/logo/300/196.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7375, '银隆新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49290.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7376, 'YAMAHA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148263.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7377, '易电易行', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148265.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7378, '运良', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168440.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7379, '驭胜', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33701.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7380, '悠遥科技', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166923.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7381, '宇通客车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/200.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7382, '永源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/199.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7383, '依维柯', 'http://pic1.jisuapi.cn/car/static/images/logo/300/198.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7384, '野马汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/197.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7385, '英菲尼迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/195.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7386, '依维柯商用车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141190.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7387, '仰望', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166924.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7388, '翼刻', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166925.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7389, '悠宝利', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165485.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7390, '裕路', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41350.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7391, '悠跑科技', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164494.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7392, '云雀汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45683.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7393, '一汽解放轻卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143349.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7394, '一汽解放', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138874.png?v=2020-09-01 11:15:33', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7395, '远航汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164717.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7396, '一汽凌河', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141922.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7397, '中通客车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148270.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7398, '重汽豪曼', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141191.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7399, '中国重汽', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138650.png?v=2020-08-20 15:57:49', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7400, '正道汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148269.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7401, '知豆', 'http://pic1.jisuapi.cn/car/static/images/logo/300/210.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7402, '智点汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148268.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7403, '智己汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141923.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7404, 'Zenvo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63808.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7405, '中华', 'http://pic1.jisuapi.cn/car/static/images/logo/300/209.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7406, '自游家', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164495.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7407, '中兴', 'http://pic1.jisuapi.cn/car/static/images/logo/300/211.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7408, '智行盒子', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164496.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7409, '777', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166926.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7410, '中植汽车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164497.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7411, '众泰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/208.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7412, '中誉', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67764.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7413, '中国重汽VGV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67383.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7414, '重汽王牌', 'http://pic1.jisuapi.cn/car/static/images/logo/300/214.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7415, '中欧房车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/212.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);
INSERT INTO `car_brand` VALUES (7416, '之诺', 'http://pic1.jisuapi.cn/car/static/images/logo/300/215.png', '2026-02-05 10:52:28', '2026-02-05 02:53:43', NULL);

-- ----------------------------
-- Table structure for car_color
-- ----------------------------
DROP TABLE IF EXISTS `car_color`;
CREATE TABLE `car_color`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `color_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '颜色名称',
  `color_hex` char(7) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '十六进制颜色值（如#FF0000）',
  `color_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '颜色示例图',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆颜色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_color
-- ----------------------------
INSERT INTO `car_color` VALUES (1, '红色', '#FF0000', 'https://tu.mianyazuju.com/2026/04/08/9ba8aebf-a9be-470b-ba70-fe3dbef0f12c.jpg', '2026-02-05 03:19:27', '2026-04-08 15:12:38', 'zh-CN');
INSERT INTO `car_color` VALUES (2, '蓝色', '#0000FF', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (3, '黑色', '#000000', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (4, '白色', '#FFFFFF', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (5, '银色', '#C0C0C0', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (6, '灰色', '#808080', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (7, '绿色', '#008000', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (8, '黄色', '#FFFF00', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (9, '棕色', '#A52A2A', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');
INSERT INTO `car_color` VALUES (10, '橙色', '#FFA500', '', '2026-02-05 03:19:27', '2026-02-05 03:19:27', 'zh-CN');

-- ----------------------------
-- Table structure for car_complaint
-- ----------------------------
DROP TABLE IF EXISTS `car_complaint`;
CREATE TABLE `car_complaint`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `problem` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '问题类型',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '投诉内容',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片证据（逗号分隔）',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户投诉' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_complaint
-- ----------------------------

-- ----------------------------
-- Table structure for car_energy
-- ----------------------------
DROP TABLE IF EXISTS `car_energy`;
CREATE TABLE `car_energy`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `energy_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '能源名称（如汽油、电动）',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '能源类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_energy
-- ----------------------------
INSERT INTO `car_energy` VALUES (1, '汽油', '2026-02-05 03:18:46', '2026-06-12 15:50:49', 'zh-CN');
INSERT INTO `car_energy` VALUES (2, '柴油', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (3, '纯电动', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (4, '插电式混合动力', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (5, '油电混合', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (6, '增程式电动', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (7, '氢燃料电池', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (8, '天然气', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (9, '乙醇', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');
INSERT INTO `car_energy` VALUES (10, '太阳能', '2026-02-05 03:18:46', '2026-02-05 03:18:46', 'zh-CN');

-- ----------------------------
-- Table structure for car_information
-- ----------------------------
DROP TABLE IF EXISTS `car_information`;
CREATE TABLE `car_information`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '车辆ID',
  `shop_id` bigint(0) NOT NULL COMMENT '所属商户ID',
  `brand_id` bigint(0) NULL DEFAULT NULL COMMENT '品牌ID',
  `model_id` bigint(0) NULL DEFAULT NULL COMMENT '型号ID',
  `type_id` bigint(0) NULL DEFAULT NULL COMMENT '种类ID',
  `licence_plate` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '车牌号（唯一）',
  `color_id` bigint(0) NULL DEFAULT NULL COMMENT '颜色ID',
  `energy_id` bigint(0) NULL DEFAULT NULL COMMENT '能源类型ID',
  `structure_id` bigint(0) NULL DEFAULT NULL COMMENT '结构ID',
  `seat_num` int(0) NULL DEFAULT NULL COMMENT '座位数',
  `gearbox` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '变速箱类型',
  `light_type_id` bigint(0) NULL DEFAULT NULL COMMENT '灯光类型ID',
  `bluetooth` tinyint(0) NULL DEFAULT 2 COMMENT '是否带蓝牙：1-有，2-无',
  `charging_port` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '充电接口类型',
  `fuel_oil` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '燃油类型',
  `seat_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '座椅材质',
  `skylight` tinyint(0) NULL DEFAULT 2 COMMENT '是否带天窗：1-有，2-无',
  `cover` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '封面图',
  `slideshow` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '轮播图（逗号分隔URL）',
  `status` tinyint(0) NULL DEFAULT 1 COMMENT '状态：1-空闲，2-禁用，3-租赁中',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `tank_capacity` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '油箱容量',
  `price` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '日均价格',
  `violation_rule_deposit_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '违章押金',
  `deposit_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '车辆押金',
  `vip_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价',
  `is_back` int(0) NULL DEFAULT 2 COMMENT '是否异地还车：1是 2否',
  `is_take` int(0) NULL DEFAULT 2 COMMENT '是否上门取送：1是 2否',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `licence_plate`(`licence_plate`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_information
-- ----------------------------
INSERT INTO `car_information` VALUES (1, 1, 6782, 639, 1, '陕A25789', 5, 4, 4, 5, '无级变速箱CVT', 5, 1, '2', '95', '名称搜索', 2, 'https://tu.mianyazuju.com/2026/08/04/3aa6b346-bc22-408c-ac5f-75728832f632.jpg', 'https://tu.mianyazuju.com/2026/08/04/faa578a4-bd9d-4f7e-8a05-c817e84513e6.jpg,https://tu.mianyazuju.com/2026/08/04/26e08347-304b-44ef-93a1-aea6b4966fb6.jpg,https://tu.mianyazuju.com/2026/08/04/6a73e745-28a5-47cf-bc3a-3f89c2a2a31d.jpg', 1, '2026-02-06 15:49:01', '2026-08-04 09:32:27', '50', '128', 200.00, 100.00, 90.00, 2, 2);
INSERT INTO `car_information` VALUES (3, 1, 6782, 640, 1, '陕A15789', 5, 4, 4, 5, '自动变速器（AT）', 5, 1, '2', '95', '名称搜索', 2, 'https://tu.mianyazuju.com/2026/08/04/bb74eafd-fb79-442e-ac9d-cc5aae94495c.jpg', 'https://tu.mianyazuju.com/2026/08/04/c6404064-266e-4e54-9b01-2486a989fcec.jpg,https://tu.mianyazuju.com/2026/08/04/fcb13781-4a3a-4185-bd84-27251ff557a2.jpg,https://tu.mianyazuju.com/2026/08/04/39bb0f23-fb37-4a7d-a567-5a042faab66a.jpg', 3, '2026-02-06 15:49:01', '2026-08-04 09:32:31', '53', '150', 200.00, 500.00, 100.00, 2, 2);
INSERT INTO `car_information` VALUES (4, 1, 6842, 1522, 1, '陕A421789', 3, 1, 1, 5, '无级变速箱CVT', 2, 1, 'USB', '95', '真皮', 1, 'https://tu.mianyazuju.com/2026/08/04/dd372a13-a8d4-4c81-9892-a5cafceea8fb.jpg', 'https://tu.mianyazuju.com/2026/08/04/793ff347-1e91-4359-8097-1c9bd22fdc38.jpg,https://tu.mianyazuju.com/2026/08/04/fc37a988-c92a-4e5f-bf06-8dba7857b075.png', 1, '2026-03-30 17:52:38', '2026-08-04 09:32:20', '90', '150', 240.00, 600.00, 125.00, 2, 2);
INSERT INTO `car_information` VALUES (5, 2, 6841, 1369, 5, '陕AE5765', 3, 6, 1, 5, '自动变速器（AT）', 5, 1, 'usb', '95', '真皮', 1, 'https://tu.mianyazuju.com/2026/08/04/53dad49a-3ec0-42a0-bd38-7c9eab9efbd4.jpg', 'https://tu.mianyazuju.com/2026/08/04/9c7183fb-9de6-40fd-9c93-2b18423f8ec0.jpg', 1, '2026-04-07 14:28:18', '2026-08-04 09:32:18', '30', '215', 10.00, 20.00, 198.00, 2, 2);
INSERT INTO `car_information` VALUES (7, 4, 6843, 1640, 4, '陕A123456', 4, 4, 2, 5, '变速箱1', 6, 1, '3个', '92', '可加热座椅', 1, 'https://tu.mianyazuju.com/2026/08/04/fd37bb48-ab76-4953-9849-01652c129747.jpg', 'https://tu.mianyazuju.com/2026/08/04/dbe6c8de-8efc-4cd9-9938-dcf673c3ed8d.jpg', 1, '2026-04-16 17:14:14', '2026-08-04 09:32:22', '18', '120', 200.00, 500.00, 100.00, 1, 1);
INSERT INTO `car_information` VALUES (8, 4, 6782, 639, 4, '陕QWE0002', 1, 1, 4, 6, '变速箱一', 1, 1, '2个', '98', '可加热', 1, 'https://tu.mianyazuju.com/2026/08/04/3aa6b346-bc22-408c-ac5f-75728832f632.jpg', 'https://tu.mianyazuju.com/2026/08/04/faa578a4-bd9d-4f7e-8a05-c817e84513e6.jpg,https://tu.mianyazuju.com/2026/08/04/26e08347-304b-44ef-93a1-aea6b4966fb6.jpg,https://tu.mianyazuju.com/2026/08/04/6a73e745-28a5-47cf-bc3a-3f89c2a2a31d.jpg', 1, '2026-04-21 15:34:35', '2026-08-04 09:32:27', '63', '250', 150.00, 500.00, 200.00, 1, 1);
INSERT INTO `car_information` VALUES (9, 4, 6782, 639, 1, '2', 1, 1, 1, 6, '1', 11, 2, '3', '4', '7', 1, 'https://tu.mianyazuju.com/2026/08/04/3aa6b346-bc22-408c-ac5f-75728832f632.jpg', 'https://tu.mianyazuju.com/2026/08/04/faa578a4-bd9d-4f7e-8a05-c817e84513e6.jpg,https://tu.mianyazuju.com/2026/08/04/26e08347-304b-44ef-93a1-aea6b4966fb6.jpg,https://tu.mianyazuju.com/2026/08/04/6a73e745-28a5-47cf-bc3a-3f89c2a2a31d.jpg', 1, '2026-04-30 10:26:34', '2026-08-04 09:32:27', '5', '8', 11.00, 0.00, 9.00, 2, 2);
INSERT INTO `car_information` VALUES (10, 5, 6782, 640, 4, '陕AQ1111', 1, 1, 1, 5, '100km/h', 3, 1, '2', '98', '座椅', 1, 'https://tu.mianyazuju.com/2026/08/04/bb74eafd-fb79-442e-ac9d-cc5aae94495c.jpg', 'https://tu.mianyazuju.com/2026/08/04/c6404064-266e-4e54-9b01-2486a989fcec.jpg,https://tu.mianyazuju.com/2026/08/04/fcb13781-4a3a-4185-bd84-27251ff557a2.jpg,https://tu.mianyazuju.com/2026/08/04/39bb0f23-fb37-4a7d-a567-5a042faab66a.jpg', 1, '2026-06-12 15:55:02', '2026-08-04 09:32:31', '50', '100', 200.00, 500.00, 80.00, 1, 1);
INSERT INTO `car_information` VALUES (11, 7, 6782, 639, 1, '晋RF2568', 1, 1, 2, 6, '无极', 11, 1, '2', '95', '真皮', 1, 'https://tu.mianyazuju.com/2026/08/04/3aa6b346-bc22-408c-ac5f-75728832f632.jpg', 'https://tu.mianyazuju.com/2026/08/04/faa578a4-bd9d-4f7e-8a05-c817e84513e6.jpg,https://tu.mianyazuju.com/2026/08/04/26e08347-304b-44ef-93a1-aea6b4966fb6.jpg,https://tu.mianyazuju.com/2026/08/04/6a73e745-28a5-47cf-bc3a-3f89c2a2a31d.jpg', 1, '2026-07-29 13:45:35', '2026-08-04 09:32:27', '50', '110', 200.00, 300.00, 100.00, 2, 2);

-- ----------------------------
-- Table structure for car_light_type
-- ----------------------------
DROP TABLE IF EXISTS `car_light_type`;
CREATE TABLE `car_light_type`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `light_type_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '灯光类型名称',
  `img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '示意图',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '远/近光灯类型' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_light_type
-- ----------------------------
INSERT INTO `car_light_type` VALUES (1, '卤素大灯', 'https://tu.mianyazuju.com/2026/04/09/d512542d-dc06-4e8b-8478-e475320e6484.jpg', '2026-02-05 03:20:13', '2026-04-09 16:30:30', 'zh-CN');
INSERT INTO `car_light_type` VALUES (2, '氙气大灯（HID）', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (3, 'LED大灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (4, '激光大灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (5, '矩阵式LED大灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (6, '自适应大灯（AFS）', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (7, '远近光一体大灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (8, '普通远光灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (9, '普通近光灯', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (10, '智能远光灯辅助', NULL, '2026-02-05 03:20:13', '2026-02-05 03:20:13', 'zh-CN');
INSERT INTO `car_light_type` VALUES (11, '老式大灯', 'https://tu.mianyazuju.com/2026/04/09/635cfa07-92a1-4b27-8c97-489f59858eb0.jpg', '2026-04-09 17:17:16', '2026-04-09 17:17:16', NULL);

-- ----------------------------
-- Table structure for car_model
-- ----------------------------
DROP TABLE IF EXISTS `car_model`;
CREATE TABLE `car_model`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `brand_id` bigint(0) NULL DEFAULT NULL COMMENT '品牌ID',
  `model_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '型号名称',
  `model_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '型号图片',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1782 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆型号' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_model
-- ----------------------------
INSERT INTO `car_model` VALUES (639, 6782, '阿维塔11', 'https://tu.mianyazuju.com/2026/08/04/3aa6b346-bc22-408c-ac5f-75728832f632.jpg', '2026-02-05 10:59:43', '2026-08-04 09:32:27', NULL);
INSERT INTO `car_model` VALUES (640, 6782, '阿维塔12', 'https://tu.mianyazuju.com/2026/08/04/bb74eafd-fb79-442e-ac9d-cc5aae94495c.jpg', '2026-02-05 10:59:43', '2026-08-04 09:32:31', NULL);
INSERT INTO `car_model` VALUES (641, 6783, 'AF8 Cassini', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148341.jpg', '2026-02-05 10:59:43', '2026-04-24 13:31:08', NULL);
INSERT INTO `car_model` VALUES (642, 6783, 'Arash AF10', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148342.jpg', '2026-02-05 10:59:43', '2026-04-24 13:31:10', NULL);
INSERT INTO `car_model` VALUES (643, 6784, 'Agile Automotive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148338.jpg', '2026-02-05 10:59:43', '2026-04-24 13:31:37', NULL);
INSERT INTO `car_model` VALUES (644, 6784, 'Agile Automotive SCX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148339.jpg', '2026-02-05 10:59:43', '2026-04-24 13:31:38', NULL);
INSERT INTO `car_model` VALUES (645, 6785, 'ALPINA B4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33876.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:55', NULL);
INSERT INTO `car_model` VALUES (646, 6785, 'ALPINA B3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63909.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (647, 6785, 'ALPINA D4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128539.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (648, 6785, 'ALPINA D5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128540.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (649, 6785, 'ALPINA D3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130575.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (650, 6785, 'ALPINA XB7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131063.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (651, 6785, 'ALPINA B5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131891.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (652, 6785, 'ALPINA B8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143401.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (653, 6785, 'ALPINA XD3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145639.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (654, 6785, 'ALPINA XD4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145640.jpg', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (655, 6785, 'ALPINA B7   ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161294.png', '2026-02-05 10:59:43', '2026-04-24 13:32:56', NULL);
INSERT INTO `car_model` VALUES (656, 6785, 'ALPINA B12', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161295.png', '2026-02-05 10:59:43', '2026-04-24 13:32:57', NULL);
INSERT INTO `car_model` VALUES (657, 6786, 'Aria FXE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147551.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:22', NULL);
INSERT INTO `car_model` VALUES (658, 6787, 'ATS GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147549.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:24', NULL);
INSERT INTO `car_model` VALUES (659, 6788, 'ABT S3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47698.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (660, 6788, 'ABT S4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47699.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (661, 6788, 'ABT S5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47700.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (662, 6788, 'ABT S6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47701.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (663, 6788, 'ABT S8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47702.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (664, 6788, 'ABT Q7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47703.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (665, 6788, 'ABT R8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47704.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (666, 6788, 'ABT 途锐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47705.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:34', NULL);
INSERT INTO `car_model` VALUES (667, 6788, 'ABT TT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47706.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (668, 6788, 'ABT Q5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130577.jpg', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (669, 6788, 'ABT A1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160315.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (670, 6788, 'ABT A6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160316.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (671, 6788, 'ABT 高尔夫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160317.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (672, 6788, 'ABT 迈特威', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160318.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (673, 6788, 'ABT RS 4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160319.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (674, 6788, 'ABT RS 5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160320.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (675, 6788, 'ABT RS 6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160321.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (676, 6788, 'ABT RS 7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160322.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (677, 6788, 'ABT RS Q8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160323.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (678, 6788, 'ABT SQ2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160327.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (679, 6788, 'ABT SQ7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160328.png', '2026-02-05 10:59:43', '2026-04-24 13:33:43', NULL);
INSERT INTO `car_model` VALUES (680, 6788, 'ABT SQ8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160329.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (681, 6788, 'ABT A3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160330.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (682, 6788, 'ABT A4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160331.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (683, 6788, 'ABT A5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160332.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (684, 6788, 'ABT A8L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160333.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (685, 6788, 'ABT QS7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160334.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (686, 6788, 'ABT RS 3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160335.png', '2026-02-05 10:59:43', '2026-04-24 13:33:44', NULL);
INSERT INTO `car_model` VALUES (687, 6788, 'ABT S1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160336.png', '2026-02-05 10:59:43', '2026-04-24 13:33:51', NULL);
INSERT INTO `car_model` VALUES (688, 6789, 'Alef Model A', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171638.png', '2026-02-05 10:59:43', '2026-04-24 13:34:40', NULL);
INSERT INTO `car_model` VALUES (689, 6790, 'EV Sport 01', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172280.png', '2026-02-05 10:59:43', '2026-04-24 13:35:00', NULL);
INSERT INTO `car_model` VALUES (690, 6791, '阿尔卑斯纯电轿车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172282.png', '2026-02-05 10:59:43', '2026-04-24 13:35:31', NULL);
INSERT INTO `car_model` VALUES (691, 6989, '传祺GE3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40058.jpg', '2026-02-05 10:59:43', '2026-04-24 13:35:57', NULL);
INSERT INTO `car_model` VALUES (692, 6989, '传祺GA3S PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40060.gif', '2026-02-05 10:59:43', '2026-04-24 13:36:19', NULL);
INSERT INTO `car_model` VALUES (693, 6792, 'AION S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45789.jpg', '2026-02-05 10:59:43', '2026-04-24 13:36:56', NULL);
INSERT INTO `car_model` VALUES (694, 6792, 'AION LX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48367.jpg', '2026-02-05 10:59:43', '2026-04-24 13:36:57', NULL);
INSERT INTO `car_model` VALUES (695, 6792, 'AION V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128255.jpg', '2026-02-05 10:59:43', '2026-04-24 13:36:59', NULL);
INSERT INTO `car_model` VALUES (696, 6792, 'Enverge', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132344.jpg', '2026-02-05 10:59:43', '2026-04-24 13:37:27', NULL);
INSERT INTO `car_model` VALUES (697, 6792, 'AION Y', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140777.jpg', '2026-02-05 10:59:43', '2026-04-24 13:37:29', NULL);
INSERT INTO `car_model` VALUES (698, 6989, 'Entranze', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161308.png', '2026-02-05 10:59:43', '2026-04-24 13:37:54', NULL);
INSERT INTO `car_model` VALUES (699, 6792, '广汽新能源2ALL', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161309.png', '2026-02-05 10:59:43', '2026-04-24 13:38:11', NULL);
INSERT INTO `car_model` VALUES (700, 6792, '广汽新能源2U', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161310.png', '2026-02-05 10:59:43', '2026-04-24 13:38:25', NULL);
INSERT INTO `car_model` VALUES (701, 6792, '广汽新能源2US', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161311.png', '2026-02-05 10:59:43', '2026-04-24 13:38:51', NULL);
INSERT INTO `car_model` VALUES (702, 6793, 'Intensa Emozione', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140509.jpg', '2026-02-05 10:59:43', '2026-04-24 13:39:12', NULL);
INSERT INTO `car_model` VALUES (703, 6793, 'Apollo EVO', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158163.jpg', '2026-02-05 10:59:43', '2026-04-24 13:39:38', NULL);
INSERT INTO `car_model` VALUES (704, 6793, 'Apollo N', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160374.png', '2026-02-05 10:59:43', '2026-04-24 13:39:40', NULL);
INSERT INTO `car_model` VALUES (705, 6793, 'Arrow', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160375.png', '2026-02-05 10:59:43', '2026-04-24 13:41:09', NULL);
INSERT INTO `car_model` VALUES (706, 6793, 'Apollo G2J', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166165.png', '2026-02-05 10:59:43', '2026-04-24 13:41:13', NULL);
INSERT INTO `car_model` VALUES (707, 6793, 'EVision S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158165.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:29', NULL);
INSERT INTO `car_model` VALUES (708, 6793, 'EVision X', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158166.png', '2026-02-05 10:59:43', '2026-04-24 13:41:30', NULL);
INSERT INTO `car_model` VALUES (709, 6794, 'Atlis XT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140507.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:47', NULL);
INSERT INTO `car_model` VALUES (710, 6795, '爱驰U5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45793.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:53', NULL);
INSERT INTO `car_model` VALUES (711, 6795, 'RG Nathalie', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66581.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:52', NULL);
INSERT INTO `car_model` VALUES (712, 6795, '爱驰U7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67151.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:55', NULL);
INSERT INTO `car_model` VALUES (713, 6795, '爱驰U6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128256.jpg', '2026-02-05 10:59:43', '2026-04-24 13:41:56', NULL);
INSERT INTO `car_model` VALUES (714, 6796, 'Modular Vehicle', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148336.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:30', NULL);
INSERT INTO `car_model` VALUES (715, 6797, 'AC Schnitzer 1系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47708.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (716, 6797, 'AC Schnitzer 3系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47709.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (717, 6797, 'AC Schnitzer 5系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47710.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (718, 6797, 'AC Schnitzer X1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47711.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (719, 6797, 'AC Schnitzer X6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47712.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (720, 6797, 'AC Schnitzer 2系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128854.jpg', '2026-02-05 10:59:43', '2026-04-24 13:42:38', NULL);
INSERT INTO `car_model` VALUES (721, 6797, 'AC Schnitzer X5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162124.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (722, 6797, 'AC Schnitzer 6系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162125.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (723, 6797, 'AC Schnitzer 7系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162126.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (724, 6797, 'AC Schnitzer i8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162127.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (725, 6797, 'AC Schnitzer X3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162128.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (726, 6797, 'AC Schnitzer X4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162129.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (727, 6797, 'AC Schnitzer i3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162130.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (728, 6797, 'AC Schnitzer MINI', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162131.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (729, 6797, 'AC Schnitzer 4系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162132.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (730, 6797, 'AC Schnitzer M3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162133.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (731, 6797, 'AC Schnitzer M8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162134.png', '2026-02-05 10:59:43', '2026-04-24 13:42:39', NULL);
INSERT INTO `car_model` VALUES (732, 6797, 'AC Schnitzer 8系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162135.png', '2026-02-05 10:59:43', '2026-04-24 13:42:44', NULL);
INSERT INTO `car_model` VALUES (733, 6797, 'AC Schnitzer GR Supra', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162136.png', '2026-02-05 10:59:43', '2026-04-24 13:42:44', NULL);
INSERT INTO `car_model` VALUES (734, 6797, 'AC Schnitzer M4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162137.png', '2026-02-05 10:59:43', '2026-04-24 13:42:44', NULL);
INSERT INTO `car_model` VALUES (735, 6797, 'AC Schnitzer Z4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/162138.png', '2026-02-05 10:59:43', '2026-04-24 13:42:44', NULL);
INSERT INTO `car_model` VALUES (736, 6798, 'APEX AP-0', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128995.jpg', '2026-02-05 10:59:43', '2026-04-24 13:43:30', NULL);
INSERT INTO `car_model` VALUES (737, 6799, 'Ariel Atom', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148344.jpg', '2026-02-05 10:59:43', '2026-04-24 13:43:36', NULL);
INSERT INTO `car_model` VALUES (738, 6799, 'Ariel Nomad', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148345.jpg', '2026-02-05 10:59:43', '2026-04-24 13:43:37', NULL);
INSERT INTO `car_model` VALUES (739, 6799, 'Ariel Hipercar', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164761.png', '2026-02-05 10:59:43', '2026-04-24 13:43:39', NULL);
INSERT INTO `car_model` VALUES (740, 6800, 'AKXY2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167552.png', '2026-02-05 10:59:43', '2026-04-24 13:43:44', NULL);
INSERT INTO `car_model` VALUES (741, 6801, '傲旋', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158177.jpg', '2026-02-05 10:59:43', '2026-04-24 13:43:49', NULL);
INSERT INTO `car_model` VALUES (742, 6802, '问界M5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147540.png', '2026-02-05 10:59:43', '2026-04-24 13:45:13', NULL);
INSERT INTO `car_model` VALUES (743, 6802, '问界M7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164502.png', '2026-02-05 10:59:43', '2026-04-24 13:45:13', NULL);
INSERT INTO `car_model` VALUES (744, 6802, '问界M9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167537.png', '2026-02-05 10:59:43', '2026-04-24 13:45:13', NULL);
INSERT INTO `car_model` VALUES (745, 6802, '问界EH3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172275.png', '2026-02-05 10:59:43', '2026-04-24 13:45:13', NULL);
INSERT INTO `car_model` VALUES (746, 6803, '嘉远KOMI', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147524.jpg', '2026-02-05 10:59:43', '2026-04-24 13:46:09', NULL);
INSERT INTO `car_model` VALUES (747, 6804, 'Alpine A110', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49352.jpg', '2026-02-05 10:59:43', '2026-04-24 13:46:18', NULL);
INSERT INTO `car_model` VALUES (748, 6804, 'Alpine Celebration', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128504.jpg', '2026-02-05 10:59:43', '2026-04-24 13:46:18', NULL);
INSERT INTO `car_model` VALUES (749, 6804, 'Alpine Vision', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128505.jpg', '2026-02-05 10:59:43', '2026-04-24 13:46:18', NULL);
INSERT INTO `car_model` VALUES (750, 6804, 'Alpine Vision Gran Turismo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128506.jpg', '2026-02-05 10:59:43', '2026-04-24 13:46:18', NULL);
INSERT INTO `car_model` VALUES (751, 6804, 'Alpine A110 E-ternite', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164506.png', '2026-02-05 10:59:43', '2026-04-24 13:46:18', NULL);
INSERT INTO `car_model` VALUES (752, 6804, 'Alpine A4810', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164507.png', '2026-02-05 10:59:43', '2026-04-24 13:46:19', NULL);
INSERT INTO `car_model` VALUES (753, 6804, 'Alpine Alpenglow', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166183.png', '2026-02-05 10:59:43', '2026-04-24 13:46:19', NULL);
INSERT INTO `car_model` VALUES (754, 6804, 'Alpine GT X-Over', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166983.png', '2026-02-05 10:59:43', '2026-04-24 13:46:19', NULL);
INSERT INTO `car_model` VALUES (755, 6804, 'Alpine A290 Beta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170087.png', '2026-02-05 10:59:43', '2026-04-24 13:46:19', NULL);
INSERT INTO `car_model` VALUES (756, 6804, 'Alpine A424 Beta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171626.png', '2026-02-05 10:59:43', '2026-04-24 13:46:19', NULL);
INSERT INTO `car_model` VALUES (757, 6805, 'AURA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164509.png', '2026-02-05 10:59:43', '2026-04-24 13:46:57', NULL);
INSERT INTO `car_model` VALUES (758, 6806, 'Abarth 500e', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164511.png', '2026-02-05 10:59:43', '2026-04-24 13:47:03', NULL);
INSERT INTO `car_model` VALUES (759, 6806, 'Abarth 595', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164513.png', '2026-02-05 10:59:43', '2026-04-24 13:47:03', NULL);
INSERT INTO `car_model` VALUES (760, 6806, 'Abarth 695', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164514.png', '2026-02-05 10:59:43', '2026-04-24 13:47:03', NULL);
INSERT INTO `car_model` VALUES (761, 6806, 'Abarth 124', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164515.png', '2026-02-05 10:59:43', '2026-04-24 13:47:03', NULL);
INSERT INTO `car_model` VALUES (762, 6807, 'AZNOM Palladium', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164517.png', '2026-02-05 10:59:43', '2026-04-24 13:47:10', NULL);
INSERT INTO `car_model` VALUES (763, 6808, 'AEHRA SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165526.png', '2026-02-05 10:59:43', '2026-04-24 13:47:15', NULL);
INSERT INTO `car_model` VALUES (764, 6808, 'AEHRA Sedan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171627.png', '2026-02-05 10:59:43', '2026-04-24 13:47:17', NULL);
INSERT INTO `car_model` VALUES (765, 6809, 'Alpha Jax', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166985.png', '2026-02-05 10:59:43', '2026-04-24 13:47:26', NULL);
INSERT INTO `car_model` VALUES (766, 6809, 'Alpha Ace', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166986.png', '2026-02-05 10:59:43', '2026-04-24 13:47:27', NULL);
INSERT INTO `car_model` VALUES (767, 6809, 'Montage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166987.png', '2026-02-05 10:59:43', '2026-04-24 13:47:59', NULL);
INSERT INTO `car_model` VALUES (768, 6810, '锐行者', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148353.jpg', '2026-02-05 10:59:43', '2026-04-24 13:48:26', NULL);
INSERT INTO `car_model` VALUES (769, 6902, '挑战者系列', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170079.png', '2026-02-05 10:59:43', '2026-04-24 13:49:24', NULL);
INSERT INTO `car_model` VALUES (770, 6810, '征服者系列', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170080.png', '2026-02-05 10:59:43', '2026-04-24 13:50:08', NULL);
INSERT INTO `car_model` VALUES (771, 6811, '宝斯通', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148351.jpg', '2026-02-05 10:59:43', '2026-04-24 13:50:35', NULL);
INSERT INTO `car_model` VALUES (772, 6811, '安凯快乐运', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163371.png', '2026-02-05 10:59:43', '2026-04-24 13:50:37', NULL);
INSERT INTO `car_model` VALUES (773, 6811, '安凯Q5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163991.png', '2026-02-05 10:59:43', '2026-04-24 13:50:39', NULL);
INSERT INTO `car_model` VALUES (774, 6812, 'Aviar R67', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148349.jpg', '2026-02-05 10:59:43', '2026-04-24 13:50:55', NULL);
INSERT INTO `car_model` VALUES (775, 6813, 'Senat', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148347.jpg', '2026-02-05 10:59:43', '2026-04-24 13:51:18', NULL);
INSERT INTO `car_model` VALUES (776, 6813, 'Komendant', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160378.png', '2026-02-05 10:59:43', '2026-04-24 13:52:06', NULL);
INSERT INTO `car_model` VALUES (777, 6814, 'Truck Mad', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167544.png', '2026-02-05 10:59:43', '2026-04-24 13:52:58', NULL);
INSERT INTO `car_model` VALUES (778, 6814, 'AIAT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167545.png', '2026-02-05 10:59:43', '2026-04-24 13:53:15', NULL);
INSERT INTO `car_model` VALUES (779, 6814, 'ISE·智享', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167546.png', '2026-02-05 10:59:43', '2026-04-24 13:53:29', NULL);
INSERT INTO `car_model` VALUES (780, 6815, 'Afeela Prototype', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167548.png', '2026-02-05 10:59:43', '2026-04-24 13:53:48', NULL);
INSERT INTO `car_model` VALUES (781, 6816, 'Aska A5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167550.png', '2026-02-05 10:59:43', '2026-04-24 13:54:07', NULL);
INSERT INTO `car_model` VALUES (782, 6817, '艾康尼克7系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48381.jpg', '2026-02-05 10:59:43', '2026-04-24 13:54:26', NULL);
INSERT INTO `car_model` VALUES (783, 7063, 'MUSE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160337.png', '2026-02-05 10:59:43', '2026-04-24 13:55:50', NULL);
INSERT INTO `car_model` VALUES (784, 6818, 'Aspark Owl', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67154.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:23', NULL);
INSERT INTO `car_model` VALUES (785, 6819, '奥迪A3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/220.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (786, 6819, '奥迪A4L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/221.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (787, 6819, '奥迪A6L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/222.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (788, 6819, '奥迪Q3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/223.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (789, 6819, '奥迪Q5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/224.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (790, 6819, '奥迪A4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/225.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (791, 6819, '奥迪100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/226.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (792, 6819, '奥迪200', 'http://pic1.jisuapi.cn/car/static/images/logo/300/227.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (793, 6819, '奥迪Q2L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/251.JPG', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (794, 6819, '奥迪Q5L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44589.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (795, 6819, '奥迪Q3 Sportback', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142960.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (796, 6819, '奥迪Q5L Sportback', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142961.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:32', NULL);
INSERT INTO `car_model` VALUES (797, 6819, '奥迪A1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/229.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (798, 6819, '奥迪A3(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/230.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (799, 6819, '奥迪A4(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/232.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (800, 6819, '奥迪A5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/234.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (801, 6819, '奥迪A6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/235.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (802, 6819, '奥迪A7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/237.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (803, 6819, '奥迪A8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/238.png', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (804, 6819, '奥迪Q3(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/240.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (805, 6819, '奥迪Q5(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/241.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (806, 6819, '奥迪Q7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/242.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (807, 6819, '奥迪TT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/249.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:33', NULL);
INSERT INTO `car_model` VALUES (808, 6819, '奥迪Q8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/252.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (809, 6819, '奥迪Q4(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49292.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (810, 6819, '奥迪A9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142963.png', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (811, 6819, '奥迪Q2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142964.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (812, 6819, '奥迪quattro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142965.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (813, 6819, '奥迪R18', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142966.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (814, 6819, '奥迪TT offroad', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142967.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (815, 6819, '奥迪100(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142968.png', '2026-02-05 10:59:43', '2026-04-24 13:56:39', NULL);
INSERT INTO `car_model` VALUES (816, 6819, '奥迪80', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142969.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (817, 6819, '奥迪A2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142970.png', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (818, 6819, '奥迪Coupe', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142971.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (819, 6819, '奥迪Cross', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142972.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (820, 6819, 'Nanuk', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142973.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (821, 6819, '奥迪Q9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158100.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (822, 6819, '奥迪S8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/239.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (823, 6819, '奥迪R8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/243.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (824, 6819, '奥迪S3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/244.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (825, 6819, '奥迪S5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/245.JPG', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (826, 6819, '奥迪S6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/246.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (827, 6819, '奥迪S7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/247.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (828, 6819, '奥迪SQ5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/248.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:40', NULL);
INSERT INTO `car_model` VALUES (829, 6819, '奥迪S4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/254.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (830, 6819, '奥迪RS 5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/256.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (831, 6819, '奥迪RS 7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/257.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (832, 6819, '奥迪RS 6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/258.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (833, 6819, '奥迪TTS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40005.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (834, 6819, '奥迪RS 3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40006.gif', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (835, 6819, '奥迪TT RS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40007.gif', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (836, 6819, '奥迪RS 4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41351.gif', '2026-02-05 10:59:43', '2026-04-24 13:56:41', NULL);
INSERT INTO `car_model` VALUES (837, 6819, '奥迪RS Q8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63809.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:46', NULL);
INSERT INTO `car_model` VALUES (838, 6819, '奥迪SQ7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63810.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (839, 6819, '奥迪SQ8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63811.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (840, 6819, '奥迪RS Q3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65635.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (841, 6819, '奥迪SQ2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65636.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (842, 6819, '奥迪S1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142987.png', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (843, 6819, '奥迪SQ5 Sportback', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164719.png', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (844, 6819, '奥迪A6L 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40001.gif', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (845, 6819, '奥迪Q2L e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48273.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (846, 6819, '奥迪Q4 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49291.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (847, 6819, '奥迪e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142962.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:47', NULL);
INSERT INTO `car_model` VALUES (848, 6819, '奥迪Q6 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167437.png', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (849, 6819, '奥迪A3 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40003.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (850, 6819, '奥迪Q7 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40004.gif', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (851, 6819, '奥迪e-tron(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45684.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (852, 6819, '奥迪e-tron GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45685.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (853, 6819, '奥迪Q4 e-tron(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48274.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (854, 6819, '奥迪A7 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65633.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (855, 6819, '奥迪A8 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65634.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (856, 6819, '奥迪AI:ME', 'http://pic1.jisuapi.cn/car/static/images/logo/300/127670.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (857, 6819, '奥迪Q5 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128203.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (858, 6819, '奥迪A6 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142974.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:48', NULL);
INSERT INTO `car_model` VALUES (859, 6819, '奥迪Aicon', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142975.png', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (860, 6819, '奥迪allroad', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142976.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (861, 6819, '奥迪Elaine', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142977.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (862, 6819, '奥迪PB18', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142978.png', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (863, 6819, '奥迪Q8 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142979.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (864, 6819, 'AI:TRAIL quattro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142980.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (865, 6819, '奥迪e-tron Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142981.png', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (866, 6819, '奥迪e-tron Vision Gran Turismo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142982.jpg', '2026-02-05 10:59:43', '2026-04-24 13:56:49', NULL);
INSERT INTO `car_model` VALUES (867, 6819, '奥迪h-tron quattro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142983.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:52', NULL);
INSERT INTO `car_model` VALUES (868, 6819, 'Prologue', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142984.png', '2026-02-05 10:59:43', '2026-04-24 13:57:31', NULL);
INSERT INTO `car_model` VALUES (869, 6819, '奥迪Urban', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142985.png', '2026-02-05 10:59:43', '2026-04-24 13:56:57', NULL);
INSERT INTO `car_model` VALUES (870, 6819, 'Crosslane Coupe', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142986.png', '2026-02-05 10:59:43', '2026-04-24 13:57:46', NULL);
INSERT INTO `car_model` VALUES (871, 6819, '奥迪A6 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144927.png', '2026-02-05 10:59:43', '2026-04-24 13:56:55', NULL);
INSERT INTO `car_model` VALUES (872, 6819, 'Grandsphere', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146663.png', '2026-02-05 10:59:43', '2026-04-24 13:58:00', NULL);
INSERT INTO `car_model` VALUES (873, 6819, 'Skysphere', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146664.PNG', '2026-02-05 10:59:43', '2026-04-24 13:58:12', NULL);
INSERT INTO `car_model` VALUES (874, 6819, '奥迪Q6 e-tron(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148271.PNG', '2026-02-05 10:59:43', '2026-04-24 13:56:58', NULL);
INSERT INTO `car_model` VALUES (875, 6819, '奥迪Q3新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159973.PNG', '2026-02-05 10:59:43', '2026-04-24 13:57:00', NULL);
INSERT INTO `car_model` VALUES (876, 6819, '奥迪A0', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159974.png', '2026-02-05 10:59:43', '2026-04-24 13:57:01', NULL);
INSERT INTO `car_model` VALUES (877, 6819, 'Urbansphere', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161917.PNG', '2026-02-05 10:59:43', '2026-04-24 13:58:23', NULL);
INSERT INTO `car_model` VALUES (878, 6819, 'Activesphere', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164718.png', '2026-02-05 10:59:43', '2026-04-24 13:58:37', NULL);
INSERT INTO `car_model` VALUES (879, 6819, '奥迪Q8 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166927.png', '2026-02-05 10:59:43', '2026-04-24 13:57:03', NULL);
INSERT INTO `car_model` VALUES (880, 6819, '奥迪Q8 e-tron Sportback', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166928.png', '2026-02-05 10:59:43', '2026-04-24 13:57:04', NULL);
INSERT INTO `car_model` VALUES (881, 6819, 'Audi EP4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172234.png', '2026-02-05 10:59:43', '2026-04-24 13:57:07', NULL);
INSERT INTO `car_model` VALUES (882, 6819, '奥迪A7L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142959.jpg', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (883, 6819, '奥迪Q6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158099.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (884, 6819, '奥迪RS e-tron GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143351.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (885, 6819, '奥迪RS Q e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146107.jpg', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (886, 6819, '奥迪S1 e-tron ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158925.PNG', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (887, 6819, '奥迪RS Q6 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160855.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (888, 6819, '奥迪SQ8 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166929.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (889, 6819, '奥迪SQ8 e-tron Sportback', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166930.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (890, 6819, '奥迪RS 6 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168441.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (891, 6819, '奥迪F1概念车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169996.png', '2026-02-05 10:59:43', '2026-04-24 13:57:13', NULL);
INSERT INTO `car_model` VALUES (892, 6819, '奥迪Q5 e-tron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144926.png', '2026-02-05 10:59:43', '2026-04-24 13:57:14', NULL);
INSERT INTO `car_model` VALUES (893, 6820, '阿斯顿·马丁DB9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/260.JPG', '2026-02-05 10:59:43', '2026-04-24 13:58:45', NULL);
INSERT INTO `car_model` VALUES (894, 6820, '阿斯顿·马丁DBS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/261.jpg', '2026-02-05 10:59:43', '2026-04-24 13:58:45', NULL);
INSERT INTO `car_model` VALUES (895, 6820, 'Lagonda', 'http://pic1.jisuapi.cn/car/static/images/logo/300/262.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:44', NULL);
INSERT INTO `car_model` VALUES (896, 6820, 'Rapide', 'http://pic1.jisuapi.cn/car/static/images/logo/300/263.JPG', '2026-02-05 10:59:43', '2026-04-24 14:00:00', NULL);
INSERT INTO `car_model` VALUES (897, 6820, 'V12 Vantage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/264.jpg', '2026-02-05 10:59:43', '2026-04-24 14:00:13', NULL);
INSERT INTO `car_model` VALUES (898, 6820, 'V8 Vantage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/265.jpg', '2026-02-05 10:59:43', '2026-04-24 14:00:16', NULL);
INSERT INTO `car_model` VALUES (899, 6820, 'Vanquish', 'http://pic1.jisuapi.cn/car/static/images/logo/300/266.JPG', '2026-02-05 10:59:43', '2026-04-24 14:00:30', NULL);
INSERT INTO `car_model` VALUES (900, 6820, 'Virage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/267.jpg', '2026-02-05 10:59:43', '2026-04-24 14:00:41', NULL);
INSERT INTO `car_model` VALUES (901, 6820, 'V12 Zagato', 'http://pic1.jisuapi.cn/car/static/images/logo/300/268.JPG', '2026-02-05 10:59:43', '2026-04-24 14:00:50', NULL);
INSERT INTO `car_model` VALUES (902, 6820, '阿斯顿·马丁DB7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/269.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:00', NULL);
INSERT INTO `car_model` VALUES (903, 6820, '阿斯顿·马丁One-77', 'http://pic1.jisuapi.cn/car/static/images/logo/300/270.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:00', NULL);
INSERT INTO `car_model` VALUES (904, 6820, '阿斯顿·马丁DB11', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33703.JPG', '2026-02-05 10:59:43', '2026-04-24 13:59:00', NULL);
INSERT INTO `car_model` VALUES (905, 6820, '阿斯顿·马丁DBX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63812.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:00', NULL);
INSERT INTO `car_model` VALUES (906, 6820, 'V12 SPEEDSTER', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128495.jpg', '2026-02-05 10:59:43', '2026-04-24 14:01:04', NULL);
INSERT INTO `car_model` VALUES (907, 6820, '阿斯顿·马丁CC100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129699.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:07', NULL);
INSERT INTO `car_model` VALUES (908, 6820, '阿斯顿·马丁DB10', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129700.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:07', NULL);
INSERT INTO `car_model` VALUES (909, 6820, '阿斯顿·马丁DB5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129701.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:08', NULL);
INSERT INTO `car_model` VALUES (910, 6820, '阿斯顿·马丁DB6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129702.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:08', NULL);
INSERT INTO `car_model` VALUES (911, 6820, '阿斯顿·马丁DP-100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129703.jpg', '2026-02-05 10:59:43', '2026-04-24 13:59:08', NULL);
INSERT INTO `car_model` VALUES (912, 6820, 'Cygnet', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129704.jpg', '2026-02-05 10:59:43', '2026-04-24 14:01:24', NULL);
INSERT INTO `car_model` VALUES (913, 6820, '拉共达Taraf', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129705.jpg', '2026-02-05 10:59:43', '2026-04-24 14:01:53', NULL);
INSERT INTO `car_model` VALUES (914, 6820, 'Vulcan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129706.jpg', '2026-02-05 10:59:43', '2026-04-24 14:02:21', NULL);
INSERT INTO `car_model` VALUES (915, 6820, '战神', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129707.jpg', '2026-02-05 10:59:43', '2026-04-24 14:02:47', NULL);
INSERT INTO `car_model` VALUES (916, 6820, 'Victor', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138994.jpg', '2026-02-05 10:59:43', '2026-04-24 14:03:02', NULL);
INSERT INTO `car_model` VALUES (917, 6820, 'Bulldog', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158101.jpg', '2026-02-05 10:59:43', '2026-04-24 14:03:14', NULL);
INSERT INTO `car_model` VALUES (918, 6820, '阿斯顿·马丁DBR22', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164720.png', '2026-02-05 10:59:43', '2026-04-24 13:59:11', NULL);
INSERT INTO `car_model` VALUES (919, 6820, '阿斯顿·马丁DB12', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169997.png', '2026-02-05 10:59:43', '2026-04-24 13:59:11', NULL);
INSERT INTO `car_model` VALUES (920, 6820, 'Valour', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172235.png', '2026-02-05 10:59:43', '2026-04-24 14:03:30', NULL);
INSERT INTO `car_model` VALUES (921, 6820, 'Valhalla', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48275.jpg', '2026-02-05 10:59:43', '2026-04-24 14:03:43', NULL);
INSERT INTO `car_model` VALUES (922, 6820, 'Rapide E', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48278.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:02', NULL);
INSERT INTO `car_model` VALUES (923, 6820, 'Heritage EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129708.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:14', NULL);
INSERT INTO `car_model` VALUES (924, 6821, 'ALFA GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/273.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:27', NULL);
INSERT INTO `car_model` VALUES (925, 6821, 'ALFA 156', 'http://pic1.jisuapi.cn/car/static/images/logo/300/275.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:29', NULL);
INSERT INTO `car_model` VALUES (926, 6821, 'ALFA 166', 'http://pic1.jisuapi.cn/car/static/images/logo/300/276.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:31', NULL);
INSERT INTO `car_model` VALUES (927, 6821, 'Giulia', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40008.jpg', '2026-02-05 10:59:43', '2026-04-24 14:04:47', NULL);
INSERT INTO `car_model` VALUES (928, 6821, 'Stelvio斯坦维', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40009.jpg', '2026-02-05 10:59:43', '2026-04-24 14:05:00', NULL);
INSERT INTO `car_model` VALUES (929, 6821, 'Tonale', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48279.jpg', '2026-02-05 10:59:43', '2026-04-24 14:05:17', NULL);
INSERT INTO `car_model` VALUES (930, 6821, 'ALFA 4C', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128204.jpg', '2026-02-05 10:59:43', '2026-04-24 14:05:30', NULL);
INSERT INTO `car_model` VALUES (931, 6821, 'Disco Volante', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131878.jpg', '2026-02-05 10:59:43', '2026-04-24 14:05:46', NULL);
INSERT INTO `car_model` VALUES (932, 6821, 'Giulietta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131879.jpg', '2026-02-05 10:59:43', '2026-04-24 14:05:58', NULL);
INSERT INTO `car_model` VALUES (933, 6821, 'MiTo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131880.jpg', '2026-02-05 10:59:43', '2026-04-24 14:06:07', NULL);
INSERT INTO `car_model` VALUES (934, 6821, '2uettottanta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160856.png', '2026-02-05 10:59:43', '2026-04-24 14:06:15', NULL);
INSERT INTO `car_model` VALUES (935, 6821, '阿尔法·罗密欧147', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160857.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (936, 6821, '阿尔法·罗密欧159', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160858.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (937, 6821, '阿尔法·罗密欧8C', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160859.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (938, 6821, '阿尔法·罗密欧G1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160860.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (939, 6821, '阿尔法·罗密欧S.Z.', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160861.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (940, 6821, '阿尔法·罗密欧TZ3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160862.png', '2026-02-05 10:59:43', '2026-04-24 13:59:19', NULL);
INSERT INTO `car_model` VALUES (941, 6821, 'Gloria', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160863.png', '2026-02-05 10:59:43', '2026-04-24 14:07:25', NULL);
INSERT INTO `car_model` VALUES (942, 6821, 'Tonale新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166932.png', '2026-02-05 10:59:43', '2026-04-24 14:07:36', NULL);
INSERT INTO `car_model` VALUES (943, 6822, '绅宝D80', 'http://pic1.jisuapi.cn/car/static/images/logo/300/532.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:47', NULL);
INSERT INTO `car_model` VALUES (944, 6822, '绅宝CC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/533.JPG', '2026-02-05 10:59:43', '2026-04-24 14:08:52', NULL);
INSERT INTO `car_model` VALUES (945, 6822, '绅宝D20', 'http://pic1.jisuapi.cn/car/static/images/logo/300/536.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (946, 6822, '绅宝D50', 'http://pic1.jisuapi.cn/car/static/images/logo/300/537.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (947, 6822, '绅宝D60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/538.png', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (948, 6822, '绅宝D70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/539.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (949, 6822, '绅宝X25', 'http://pic1.jisuapi.cn/car/static/images/logo/300/540.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (950, 6822, '绅宝X55', 'http://pic1.jisuapi.cn/car/static/images/logo/300/541.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (951, 6822, '绅宝X65', 'http://pic1.jisuapi.cn/car/static/images/logo/300/542.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (952, 6822, '绅宝X35', 'http://pic1.jisuapi.cn/car/static/images/logo/300/543.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:53', NULL);
INSERT INTO `car_model` VALUES (953, 6822, '北京汽车E系列', 'http://pic1.jisuapi.cn/car/static/images/logo/300/552.jpg', '2026-02-05 10:59:43', '2026-04-24 14:08:54', NULL);
INSERT INTO `car_model` VALUES (954, 6822, '智行', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45697.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:20', NULL);
INSERT INTO `car_model` VALUES (955, 6822, '北京U7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45698.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:21', NULL);
INSERT INTO `car_model` VALUES (956, 6822, '北京X3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48295.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:27', NULL);
INSERT INTO `car_model` VALUES (957, 6822, '耀', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66535.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:23', NULL);
INSERT INTO `car_model` VALUES (958, 6822, '北京X7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130330.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:24', NULL);
INSERT INTO `car_model` VALUES (959, 6822, '北京U5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130822.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:24', NULL);
INSERT INTO `car_model` VALUES (960, 6822, '北京X5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132037.jpg', '2026-02-05 10:59:43', '2026-04-24 14:10:12', NULL);
INSERT INTO `car_model` VALUES (961, 6822, '北京U5 PLUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144939.jpg', '2026-02-05 10:59:43', '2026-04-24 14:09:26', NULL);
INSERT INTO `car_model` VALUES (962, 6822, '魔方', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158107.png', '2026-02-05 10:59:43', '2026-04-24 14:10:31', NULL);
INSERT INTO `car_model` VALUES (963, 6822, '北京汽车C60F', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160870.png', '2026-02-05 10:59:43', '2026-04-24 14:10:34', NULL);
INSERT INTO `car_model` VALUES (964, 6822, '北京汽车C90L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160872.png', '2026-02-05 10:59:43', '2026-04-24 14:10:34', NULL);
INSERT INTO `car_model` VALUES (965, 6822, '北京汽车T60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160873.png', '2026-02-05 10:59:43', '2026-04-24 14:10:34', NULL);
INSERT INTO `car_model` VALUES (966, 6822, 'concept900', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160874.png', '2026-02-05 10:59:43', '2026-04-24 14:10:58', NULL);
INSERT INTO `car_model` VALUES (967, 6822, 'OffSpace SUIT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160875.png', '2026-02-05 10:59:43', '2026-04-24 14:11:15', NULL);
INSERT INTO `car_model` VALUES (968, 6822, '绅宝OffSpace', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160876.png', '2026-02-05 10:59:43', '2026-04-24 14:11:18', NULL);
INSERT INTO `car_model` VALUES (969, 6822, 'OFFspace D70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161974.png', '2026-02-05 10:59:43', '2026-04-24 14:11:36', NULL);
INSERT INTO `car_model` VALUES (970, 6822, '北京EX3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45703.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:21', NULL);
INSERT INTO `car_model` VALUES (971, 6822, '北京EX5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45704.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:22', NULL);
INSERT INTO `car_model` VALUES (972, 6822, '北京EU5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63830.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:22', NULL);
INSERT INTO `car_model` VALUES (973, 6822, '北京EU7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63831.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:22', NULL);
INSERT INTO `car_model` VALUES (974, 6822, '北京X7 PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131722.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:22', NULL);
INSERT INTO `car_model` VALUES (975, 6822, 'RADIANCE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139352.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:50', NULL);
INSERT INTO `car_model` VALUES (976, 6822, '北京EU5 PLUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144940.jpg', '2026-02-05 10:59:43', '2026-04-24 14:11:51', NULL);
INSERT INTO `car_model` VALUES (977, 6822, '北京汽车C70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160871.png', '2026-02-05 10:59:43', '2026-04-24 14:11:52', NULL);
INSERT INTO `car_model` VALUES (978, 6822, '悦', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170007.png', '2026-02-05 10:59:43', '2026-04-24 14:12:12', NULL);
INSERT INTO `car_model` VALUES (979, 6823, '保时捷911', 'http://pic1.jisuapi.cn/car/static/images/logo/300/524.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:21', NULL);
INSERT INTO `car_model` VALUES (980, 6823, 'Boxster', 'http://pic1.jisuapi.cn/car/static/images/logo/300/526.jpg', '2026-02-05 10:59:43', '2026-04-24 14:13:03', NULL);
INSERT INTO `car_model` VALUES (981, 6823, 'Cayenne', 'http://pic1.jisuapi.cn/car/static/images/logo/300/527.jpg', '2026-02-05 10:59:43', '2026-04-24 14:13:14', NULL);
INSERT INTO `car_model` VALUES (982, 6823, 'Cayman', 'http://pic1.jisuapi.cn/car/static/images/logo/300/528.jpg', '2026-02-05 10:59:43', '2026-04-24 14:13:34', NULL);
INSERT INTO `car_model` VALUES (983, 6823, 'Macan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/529.jpg', '2026-02-05 10:59:43', '2026-04-24 14:14:06', NULL);
INSERT INTO `car_model` VALUES (984, 6823, 'Panamera', 'http://pic1.jisuapi.cn/car/static/images/logo/300/530.jpg', '2026-02-05 10:59:43', '2026-04-24 14:14:20', NULL);
INSERT INTO `car_model` VALUES (985, 6823, '保时捷718', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33718.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:47', NULL);
INSERT INTO `car_model` VALUES (986, 6823, '保时捷917', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49306.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:47', NULL);
INSERT INTO `car_model` VALUES (987, 6823, '保时捷935', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63828.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:48', NULL);
INSERT INTO `car_model` VALUES (988, 6823, '保时捷919', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129709.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:48', NULL);
INSERT INTO `car_model` VALUES (989, 6823, '981 Bergspyder', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129710.jpg', '2026-02-05 10:59:43', '2026-04-24 14:14:41', NULL);
INSERT INTO `car_model` VALUES (990, 6823, '保时捷356', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129711.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:50', NULL);
INSERT INTO `car_model` VALUES (991, 6823, '保时捷968', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129712.jpg', '2026-02-05 10:59:43', '2026-04-24 14:12:50', NULL);
INSERT INTO `car_model` VALUES (992, 6823, 'Carrera GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129713.jpg', '2026-02-05 10:59:43', '2026-04-24 14:14:57', NULL);
INSERT INTO `car_model` VALUES (993, 6823, '保时捷904', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140713.jpg', '2026-02-05 10:59:43', '2026-04-24 14:14:59', NULL);
INSERT INTO `car_model` VALUES (994, 6823, 'Pajun', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160013.png', '2026-02-05 10:59:43', '2026-04-24 14:15:14', NULL);
INSERT INTO `car_model` VALUES (995, 6823, '918 Spyder', 'http://pic1.jisuapi.cn/car/static/images/logo/300/525.jpg', '2026-02-05 10:59:43', '2026-04-24 14:15:25', NULL);
INSERT INTO `car_model` VALUES (996, 6823, 'Cayenne E-Hybrid', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40032.gif', '2026-02-05 10:59:43', '2026-04-24 14:15:37', NULL);
INSERT INTO `car_model` VALUES (997, 6823, 'Panamera E-Hybrid', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40033.gif', '2026-02-05 10:59:43', '2026-04-24 14:16:05', NULL);
INSERT INTO `car_model` VALUES (998, 6823, 'Taycan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44711.jpg', '2026-02-05 10:59:43', '2026-04-24 14:16:38', NULL);
INSERT INTO `car_model` VALUES (999, 6823, 'Mission E', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129714.jpg', '2026-02-05 10:59:43', '2026-04-24 14:16:51', NULL);
INSERT INTO `car_model` VALUES (1000, 6823, '99X electric', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144938.jpg', '2026-02-05 10:59:43', '2026-04-24 14:17:07', NULL);
INSERT INTO `car_model` VALUES (1001, 6823, 'Mission R', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147515.jpg', '2026-02-05 10:59:43', '2026-04-24 14:17:23', NULL);
INSERT INTO `car_model` VALUES (1002, 6823, '保时捷Vision Gran Turismo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158929.png', '2026-02-05 10:59:43', '2026-04-24 14:17:26', NULL);
INSERT INTO `car_model` VALUES (1003, 6823, 'Renndienst', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160014.png', '2026-02-05 10:59:43', '2026-04-24 14:17:41', NULL);
INSERT INTO `car_model` VALUES (1004, 6823, 'Macan 纯电动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161973.png', '2026-02-05 10:59:43', '2026-04-24 14:17:58', NULL);
INSERT INTO `car_model` VALUES (1005, 6823, '保时捷963', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163333.png', '2026-02-05 10:59:43', '2026-04-24 14:17:27', NULL);
INSERT INTO `car_model` VALUES (1006, 6823, '保时捷718 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166937.png', '2026-02-05 10:59:43', '2026-04-24 14:17:28', NULL);
INSERT INTO `car_model` VALUES (1007, 6823, '保时捷Vision 357', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167446.png', '2026-02-05 10:59:43', '2026-04-24 14:18:01', NULL);
INSERT INTO `car_model` VALUES (1008, 6823, '保时捷Vision Spyder', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167447.png', '2026-02-05 10:59:43', '2026-04-24 14:18:02', NULL);
INSERT INTO `car_model` VALUES (1009, 6823, '保时捷K1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168445.png', '2026-02-05 10:59:43', '2026-04-24 14:18:02', NULL);
INSERT INTO `car_model` VALUES (1010, 6823, 'Mission X', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171600.png', '2026-02-05 10:59:43', '2026-04-24 14:18:30', NULL);
INSERT INTO `car_model` VALUES (1011, 6824, '幻速H2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/516.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1012, 6824, '幻速H3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/517.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1013, 6824, '幻速S2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/518.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1014, 6824, '幻速S3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/519.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1015, 6824, '幻速S6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/520.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1016, 6824, '幻速H6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/522.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1017, 6824, '幻速S5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33717.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:36', NULL);
INSERT INTO `car_model` VALUES (1018, 6824, '幻速H5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40029.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1019, 6824, '幻速S7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40030.gif', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1020, 6824, '幻速C21', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160866.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1021, 6824, '幻速C60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160867.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1022, 6824, '幻速H2V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160868.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1023, 6824, '幻速S4 ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160869.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1024, 6824, '幻速S5 EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161971.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1025, 6824, '幻速H6 EV ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161972.png', '2026-02-05 10:59:43', '2026-04-24 14:18:37', NULL);
INSERT INTO `car_model` VALUES (1026, 6825, '标致2008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/477.png', '2026-02-05 10:59:43', '2026-04-24 14:18:53', NULL);
INSERT INTO `car_model` VALUES (1027, 6825, '标致3008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/478.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:53', NULL);
INSERT INTO `car_model` VALUES (1028, 6825, '标致301', 'http://pic1.jisuapi.cn/car/static/images/logo/300/479.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:53', NULL);
INSERT INTO `car_model` VALUES (1029, 6825, '标致308', 'http://pic1.jisuapi.cn/car/static/images/logo/300/480.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1030, 6825, '标致308S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/481.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1031, 6825, '标致408', 'http://pic1.jisuapi.cn/car/static/images/logo/300/482.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1032, 6825, '标致508', 'http://pic1.jisuapi.cn/car/static/images/logo/300/483.JPG', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1033, 6825, '标致206', 'http://pic1.jisuapi.cn/car/static/images/logo/300/484.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1034, 6825, '标致207', 'http://pic1.jisuapi.cn/car/static/images/logo/300/486.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1035, 6825, '标致307', 'http://pic1.jisuapi.cn/car/static/images/logo/300/488.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1036, 6825, '标致4008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33712.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1037, 6825, '标致5008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40028.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1038, 6825, '标致508L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45696.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1039, 6825, '标致408X', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163330.png', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1040, 6825, '标致207(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/492.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:54', NULL);
INSERT INTO `car_model` VALUES (1041, 6825, '标致4008(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/495.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1042, 6825, '标致RCZ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/496.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1043, 6825, '标致308(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/499.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1044, 6825, '标致206(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/501.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1045, 6825, '标致3008(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/502.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1046, 6825, '标致407', 'http://pic1.jisuapi.cn/car/static/images/logo/300/503.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1047, 6825, '标致307(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/508.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1048, 6825, '标致406', 'http://pic1.jisuapi.cn/car/static/images/logo/300/512.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1049, 6825, '标致607', 'http://pic1.jisuapi.cn/car/static/images/logo/300/513.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1050, 6825, '标致807', 'http://pic1.jisuapi.cn/car/static/images/logo/300/514.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1051, 6825, '标致208', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48294.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1052, 6825, '标致2008(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/50733.jpg', '2026-02-05 10:59:43', '2026-04-24 14:18:55', NULL);
INSERT INTO `car_model` VALUES (1053, 6825, 'Landtrek', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128207.jpg', '2026-02-05 10:59:43', '2026-04-24 14:20:35', NULL);
INSERT INTO `car_model` VALUES (1054, 6825, 'Boxer', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130103.jpg', '2026-02-05 10:59:43', '2026-04-24 14:21:41', NULL);
INSERT INTO `car_model` VALUES (1055, 6825, '标致107', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130104.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1056, 6825, '标致108', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130105.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1057, 6825, '标致301(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130106.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1058, 6825, '标致4007', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130107.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1059, 6825, '标致5008(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130108.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1060, 6825, '标致5008经典', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130109.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1061, 6825, '标致508(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130110.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1062, 6825, '标致HR1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130111.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:05', NULL);
INSERT INTO `car_model` VALUES (1063, 6825, '标致iOn', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130112.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:06', NULL);
INSERT INTO `car_model` VALUES (1064, 6825, 'EXALT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130113.jpg', '2026-02-05 10:59:43', '2026-04-24 14:21:52', NULL);
INSERT INTO `car_model` VALUES (1065, 6825, 'Expert', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130114.jpg', '2026-02-05 10:59:43', '2026-04-24 14:22:03', NULL);
INSERT INTO `car_model` VALUES (1066, 6825, 'ONYX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130115.jpg', '2026-02-05 10:59:43', '2026-04-24 14:22:15', NULL);
INSERT INTO `car_model` VALUES (1067, 6825, 'Partner', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130116.jpg', '2026-02-05 10:59:43', '2026-04-24 14:22:27', NULL);
INSERT INTO `car_model` VALUES (1068, 6825, 'Pick Up', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130117.jpg', '2026-02-05 10:59:43', '2026-04-24 14:26:05', NULL);
INSERT INTO `car_model` VALUES (1069, 6825, 'Rifter', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130118.jpg', '2026-02-05 10:59:43', '2026-04-24 14:26:18', NULL);
INSERT INTO `car_model` VALUES (1070, 6825, 'TRAVELLER', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130119.jpg', '2026-02-05 10:59:43', '2026-04-24 14:26:27', NULL);
INSERT INTO `car_model` VALUES (1071, 6825, 'Urban Crossover', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130120.jpg', '2026-02-05 10:59:43', '2026-04-24 14:26:39', NULL);
INSERT INTO `car_model` VALUES (1072, 6825, '标致Vision Gran Turismo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130121.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:11', NULL);
INSERT INTO `car_model` VALUES (1073, 6825, '标致9X8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146110.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:11', NULL);
INSERT INTO `car_model` VALUES (1074, 6825, '标致6008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161965.png', '2026-02-05 10:59:43', '2026-04-24 14:19:11', NULL);
INSERT INTO `car_model` VALUES (1075, 6825, '标致408 GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161966.png', '2026-02-05 10:59:43', '2026-04-24 14:19:12', NULL);
INSERT INTO `car_model` VALUES (1076, 6825, '标致608', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161967.png', '2026-02-05 10:59:43', '2026-04-24 14:19:12', NULL);
INSERT INTO `car_model` VALUES (1077, 6825, 'e-Partner', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161968.png', '2026-02-05 10:59:43', '2026-04-24 14:26:49', NULL);
INSERT INTO `car_model` VALUES (1078, 6825, '标致e-Expert', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161969.png', '2026-02-05 10:59:43', '2026-04-24 14:19:17', NULL);
INSERT INTO `car_model` VALUES (1079, 6825, '标致408(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163331.png', '2026-02-05 10:59:43', '2026-04-24 14:19:17', NULL);
INSERT INTO `car_model` VALUES (1080, 6825, '标致508L PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48293.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:17', NULL);
INSERT INTO `car_model` VALUES (1081, 6825, '标致4008 PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63827.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:17', NULL);
INSERT INTO `car_model` VALUES (1082, 6825, '标致e2008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67126.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:17', NULL);
INSERT INTO `car_model` VALUES (1083, 6825, '标致e2008(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/50735.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:19', NULL);
INSERT INTO `car_model` VALUES (1084, 6825, '标致e-208', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65644.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:19', NULL);
INSERT INTO `car_model` VALUES (1085, 6825, '标致508 PHEV(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128304.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:19', NULL);
INSERT INTO `car_model` VALUES (1086, 6825, '5 by Peugeot', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130122.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:06', NULL);
INSERT INTO `car_model` VALUES (1087, 6825, '标致3008 PHEV(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130123.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1088, 6825, '标致BB1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130124.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1089, 6825, '标致EX1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130125.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1090, 6825, '标致HX1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130126.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1091, 6825, '标致SR1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130127.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1092, 6825, '标致SXC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130128.jpg', '2026-02-05 10:59:43', '2026-04-24 14:19:24', NULL);
INSERT INTO `car_model` VALUES (1093, 6825, 'e-Legend', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130129.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1094, 6825, 'Fractal', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130130.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1095, 6825, 'Instinct', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130131.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1096, 6825, 'L500 R HYBRID', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130132.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1097, 6825, 'Quartz', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130133.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1098, 6825, 'e-TRAVELLER', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131255.jpg', '2026-02-05 10:59:43', '2026-04-24 14:27:21', NULL);
INSERT INTO `car_model` VALUES (1099, 6825, '标致308 PHEV(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160012.png', '2026-02-05 10:59:43', '2026-04-24 14:19:28', NULL);
INSERT INTO `car_model` VALUES (1100, 6825, '标致408 PHEV(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163332.png', '2026-02-05 10:59:43', '2026-04-24 14:19:28', NULL);
INSERT INTO `car_model` VALUES (1101, 6825, '标致E-308', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165489.png', '2026-02-05 10:59:43', '2026-04-24 14:19:32', NULL);
INSERT INTO `car_model` VALUES (1102, 6825, '标致Inception', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167445.png', '2026-02-05 10:59:43', '2026-04-24 14:19:32', NULL);
INSERT INTO `car_model` VALUES (1103, 6825, '标致e5008', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169088.png', '2026-02-05 10:59:43', '2026-04-24 14:19:32', NULL);
INSERT INTO `car_model` VALUES (1104, 6826, '霸王龙探路者', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166192.png', '2026-02-05 10:59:43', '2026-04-24 14:19:39', NULL);
INSERT INTO `car_model` VALUES (1105, 6827, 'Bowler卫士', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148355.jpg', '2026-02-05 10:59:43', '2026-04-24 14:28:15', NULL);
INSERT INTO `car_model` VALUES (1106, 6828, '北汽泰普V级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158181.jpg', '2026-02-05 10:59:43', '2026-04-24 14:28:19', NULL);
INSERT INTO `car_model` VALUES (1107, 6829, '北京BJ40', 'http://pic1.jisuapi.cn/car/static/images/logo/300/551.png', '2026-02-05 10:59:43', '2026-04-24 14:32:21', NULL);
INSERT INTO `car_model` VALUES (1108, 6829, '北京BJ20', 'http://pic1.jisuapi.cn/car/static/images/logo/300/555.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:24', NULL);
INSERT INTO `car_model` VALUES (1109, 6829, '北京BJ80', 'http://pic1.jisuapi.cn/car/static/images/logo/300/556.JPG', '2026-02-05 10:59:43', '2026-04-24 14:32:24', NULL);
INSERT INTO `car_model` VALUES (1110, 6829, '北京BJ90', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45700.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1111, 6829, '北京F40', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65645.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1112, 6829, '北京BJ30', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138725.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1113, 6829, '北京BJ60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159415.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1114, 6829, '北京B61', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160877.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1115, 6829, '北京B70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160878.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1116, 6829, '北京B90', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160879.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1117, 6829, '北京BJ100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160880.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1118, 6829, 'concept500', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160881.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1119, 6829, '北京BJ80 PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161976.png', '2026-02-05 10:59:43', '2026-04-24 14:32:25', NULL);
INSERT INTO `car_model` VALUES (1120, 6829, '北京BJ80皮卡 PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161977.png', '2026-02-05 10:59:43', '2026-04-24 14:29:23', NULL);
INSERT INTO `car_model` VALUES (1121, 6830, '威旺306', 'http://pic1.jisuapi.cn/car/static/images/logo/300/559.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:38', NULL);
INSERT INTO `car_model` VALUES (1122, 6830, '威旺307', 'http://pic1.jisuapi.cn/car/static/images/logo/300/560.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:38', NULL);
INSERT INTO `car_model` VALUES (1123, 6830, '威旺M20', 'http://pic1.jisuapi.cn/car/static/images/logo/300/561.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:38', NULL);
INSERT INTO `car_model` VALUES (1124, 6830, '威旺M30', 'http://pic1.jisuapi.cn/car/static/images/logo/300/562.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:38', NULL);
INSERT INTO `car_model` VALUES (1125, 6830, '威旺M35', 'http://pic1.jisuapi.cn/car/static/images/logo/300/563.JPG', '2026-02-05 10:59:43', '2026-04-24 14:32:38', NULL);
INSERT INTO `car_model` VALUES (1126, 6830, '威旺S50', 'http://pic1.jisuapi.cn/car/static/images/logo/300/564.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:39', NULL);
INSERT INTO `car_model` VALUES (1127, 6830, '威旺205', 'http://pic1.jisuapi.cn/car/static/images/logo/300/565.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:39', NULL);
INSERT INTO `car_model` VALUES (1128, 6830, '威旺M50F', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33721.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:39', NULL);
INSERT INTO `car_model` VALUES (1129, 6830, '威旺M60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41353.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:39', NULL);
INSERT INTO `car_model` VALUES (1130, 6830, '威旺BQ5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160882.png', '2026-02-05 10:59:43', '2026-04-24 14:32:39', NULL);
INSERT INTO `car_model` VALUES (1131, 6830, '威旺T205-D', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160883.png', '2026-02-05 10:59:43', '2026-04-24 14:32:35', NULL);
INSERT INTO `car_model` VALUES (1132, 6830, '北汽威旺407EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/606.jpg', '2026-02-05 10:59:43', '2026-04-24 14:32:51', NULL);
INSERT INTO `car_model` VALUES (1133, 6830, '北汽威旺307EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160884.png', '2026-02-05 10:59:43', '2026-04-24 14:32:51', NULL);
INSERT INTO `car_model` VALUES (1134, 6830, '北汽威旺608EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160885.png', '2026-02-05 10:59:43', '2026-04-24 14:32:51', NULL);
INSERT INTO `car_model` VALUES (1135, 6831, '北汽007', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161978.png', '2026-02-05 10:59:43', '2026-04-24 14:33:22', NULL);
INSERT INTO `car_model` VALUES (1136, 6831, '212', 'http://pic1.jisuapi.cn/car/static/images/logo/300/567.jpg', '2026-02-05 10:59:43', '2026-04-24 14:34:19', NULL);
INSERT INTO `car_model` VALUES (1137, 6831, '北京BW007', 'http://pic1.jisuapi.cn/car/static/images/logo/300/568.jpg', '2026-02-05 10:59:43', '2026-04-24 14:34:35', NULL);
INSERT INTO `car_model` VALUES (1138, 6831, '北汽角斗士', 'http://pic1.jisuapi.cn/car/static/images/logo/300/569.jpg', '2026-02-05 10:59:43', '2026-04-24 14:34:39', NULL);
INSERT INTO `car_model` VALUES (1139, 6831, '陆霸', 'http://pic1.jisuapi.cn/car/static/images/logo/300/570.jpg', '2026-02-05 10:59:43', '2026-04-24 14:34:52', NULL);
INSERT INTO `car_model` VALUES (1140, 6831, '骑士S12', 'http://pic1.jisuapi.cn/car/static/images/logo/300/571.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:03', NULL);
INSERT INTO `car_model` VALUES (1141, 6831, '锐铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/572.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:12', NULL);
INSERT INTO `car_model` VALUES (1142, 6831, '越铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/573.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:14', NULL);
INSERT INTO `car_model` VALUES (1143, 6831, '勇士皮卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/574.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:23', NULL);
INSERT INTO `car_model` VALUES (1144, 6831, '战旗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/575.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:33', NULL);
INSERT INTO `car_model` VALUES (1145, 6831, '雷驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/576.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:46', NULL);
INSERT INTO `car_model` VALUES (1146, 6831, '陆铃', 'http://pic1.jisuapi.cn/car/static/images/logo/300/577.jpg', '2026-02-05 10:59:43', '2026-04-24 14:35:54', NULL);
INSERT INTO `car_model` VALUES (1147, 6831, '新城市猎人', 'http://pic1.jisuapi.cn/car/static/images/logo/300/578.jpg', '2026-02-05 10:59:43', '2026-04-24 14:36:15', NULL);
INSERT INTO `car_model` VALUES (1148, 6831, '旋风', 'http://pic1.jisuapi.cn/car/static/images/logo/300/579.jpg', '2026-02-05 10:59:43', '2026-04-24 14:36:57', NULL);
INSERT INTO `car_model` VALUES (1149, 6831, '战旗2023', 'http://pic1.jisuapi.cn/car/static/images/logo/300/580.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:07', NULL);
INSERT INTO `car_model` VALUES (1150, 6831, '勇士', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44712.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:20', NULL);
INSERT INTO `car_model` VALUES (1151, 6831, '战旗皮卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49309.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1152, 6831, '鲸卡T6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159416.png', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1153, 6831, '鲸卡T7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159417.png', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1154, 6831, '王牌M7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161979.png', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1155, 6831, '卡路里', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163334.png', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1156, 6831, '北汽豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129323.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1157, 6831, '北汽大猫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129324.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1158, 6831, '北汽小河马', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138996.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1159, 6831, '北汽小猫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138997.jpg', '2026-02-05 10:59:43', '2026-04-24 14:37:24', NULL);
INSERT INTO `car_model` VALUES (1160, 6831, '北汽大犀牛', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143357.png', '2026-02-05 10:59:43', '2026-04-24 14:37:25', NULL);
INSERT INTO `car_model` VALUES (1161, 6831, '元宝', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159418.png', '2026-02-05 10:59:43', '2026-04-24 14:37:40', NULL);
INSERT INTO `car_model` VALUES (1162, 6831, '北汽家宝', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159419.PNG', '2026-02-05 10:59:43', '2026-04-24 14:37:42', NULL);
INSERT INTO `car_model` VALUES (1163, 6831, '嫦娥MINIEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163335.png', '2026-02-05 10:59:43', '2026-04-24 14:37:54', NULL);
INSERT INTO `car_model` VALUES (1164, 6831, '王牌M7新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166939.png', '2026-02-05 10:59:43', '2026-04-24 14:38:28', NULL);
INSERT INTO `car_model` VALUES (1165, 6831, '鲸卡T7 EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168447.png', '2026-02-05 10:59:43', '2026-04-24 14:38:42', NULL);
INSERT INTO `car_model` VALUES (1166, 6832, '飞驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/582.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:02', NULL);
INSERT INTO `car_model` VALUES (1167, 6832, '慕尚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/583.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:02', NULL);
INSERT INTO `car_model` VALUES (1168, 6832, '欧陆', 'http://pic1.jisuapi.cn/car/static/images/logo/300/584.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:02', NULL);
INSERT INTO `car_model` VALUES (1169, 6832, '添越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/585.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:02', NULL);
INSERT INTO `car_model` VALUES (1170, 6832, '雅骏', 'http://pic1.jisuapi.cn/car/static/images/logo/300/587.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:02', NULL);
INSERT INTO `car_model` VALUES (1171, 6832, '雅致', 'http://pic1.jisuapi.cn/car/static/images/logo/300/588.jpg', '2026-02-05 10:59:43', '2026-04-24 14:38:17', NULL);
INSERT INTO `car_model` VALUES (1172, 6832, 'Bacalar', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128208.jpg', '2026-02-05 10:59:43', '2026-04-24 14:40:25', NULL);
INSERT INTO `car_model` VALUES (1173, 6832, 'Blower', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160886.png', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1174, 6832, 'Brooklands', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160887.png', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1175, 6832, 'EXP 10 Speed 6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160888.PNG', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1176, 6832, 'Grand Convertible', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160889.png', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1177, 6832, 'Hunaudières', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160890.png', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1178, 6832, 'SPEED SIX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163336.png', '2026-02-05 10:59:43', '2026-04-24 14:41:15', NULL);
INSERT INTO `car_model` VALUES (1179, 6832, 'Batur', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164723.png', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1180, 6832, '添越 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48297.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1181, 6832, 'EXP 100 GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128305.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1182, 6832, '飞驰 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146111.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1183, 6832, 'EXP 12 Speed 6e', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160891.png', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1184, 6832, '欧陆 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163337.png', '2026-02-05 10:59:43', '2026-04-24 14:41:16', NULL);
INSERT INTO `car_model` VALUES (1185, 6833, 'Bertone GB110', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167554.png', '2026-02-05 10:59:43', '2026-04-24 14:41:00', NULL);
INSERT INTO `car_model` VALUES (1186, 6834, 'Giotto', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167556.png', '2026-02-05 10:59:43', '2026-04-24 14:40:54', NULL);
INSERT INTO `car_model` VALUES (1187, 6835, '帅骐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148357.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:33', NULL);
INSERT INTO `car_model` VALUES (1188, 6836, '宝骏330', 'http://pic1.jisuapi.cn/car/static/images/logo/300/469.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1189, 6836, '宝骏560', 'http://pic1.jisuapi.cn/car/static/images/logo/300/470.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1190, 6836, '宝骏610', 'http://pic1.jisuapi.cn/car/static/images/logo/300/471.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1191, 6836, '宝骏630', 'http://pic1.jisuapi.cn/car/static/images/logo/300/472.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1192, 6836, '宝骏730', 'http://pic1.jisuapi.cn/car/static/images/logo/300/473.png', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1193, 6836, '乐驰', 'http://pic1.jisuapi.cn/car/static/images/logo/300/474.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1194, 6836, '宝骏310', 'http://pic1.jisuapi.cn/car/static/images/logo/300/475.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1195, 6836, '宝骏510', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33711.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:49', NULL);
INSERT INTO `car_model` VALUES (1196, 6836, '宝骏310W', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40027.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:58', NULL);
INSERT INTO `car_model` VALUES (1197, 6836, '宝骏530', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42119.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:58', NULL);
INSERT INTO `car_model` VALUES (1198, 6836, '宝骏360', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42120.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:58', NULL);
INSERT INTO `car_model` VALUES (1199, 6836, '宝骏RS-5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45695.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:58', NULL);
INSERT INTO `car_model` VALUES (1200, 6836, '宝骏RM-5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49304.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:58', NULL);
INSERT INTO `car_model` VALUES (1201, 6836, '宝骏RC-6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49305.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1202, 6836, '宝骏RS-3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63826.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1203, 6836, '宝骏RS-7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67152.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1204, 6836, '宝骏RC-5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128855.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1205, 6836, '宝骏RM-C', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129359.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1206, 6836, '宝骏Valli', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143413.jpg', '2026-02-05 10:59:43', '2026-04-24 14:41:59', NULL);
INSERT INTO `car_model` VALUES (1207, 6836, 'City Car', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160009.png', '2026-02-05 10:59:43', '2026-04-24 14:42:17', NULL);
INSERT INTO `car_model` VALUES (1208, 6836, '宝骏E100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42122.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1209, 6836, '宝骏E200', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45407.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1210, 6836, '宝骏E300', 'http://pic1.jisuapi.cn/car/static/images/logo/300/69277.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1211, 6836, '宝骏RS-5 PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130141.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1212, 6836, '宝骏KiWi EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145211.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1213, 6836, '智慧概念车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160010.png', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1214, 6836, '宝骏悦也', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165506.png', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1215, 6836, '宝骏云朵', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170005.png', '2026-02-05 10:59:43', '2026-04-24 14:42:21', NULL);
INSERT INTO `car_model` VALUES (1216, 6836, '宝骏悦也皮卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170006.png', '2026-02-05 10:59:43', '2026-04-24 14:42:22', NULL);
INSERT INTO `car_model` VALUES (1217, 6836, '宝骏EQ200', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172239.png', '2026-02-05 10:59:43', '2026-04-24 14:42:22', NULL);
INSERT INTO `car_model` VALUES (1218, 6837, 'La JOYA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148359.jpg', '2026-02-05 10:59:43', '2026-04-24 14:42:46', NULL);
INSERT INTO `car_model` VALUES (1219, 6838, 'GT Opus 1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166182.png', '2026-02-05 10:59:43', '2026-04-24 14:43:08', NULL);
INSERT INTO `car_model` VALUES (1220, 6839, '艾力绅', 'http://pic1.jisuapi.cn/car/static/images/logo/300/288.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:30', NULL);
INSERT INTO `car_model` VALUES (1221, 6839, '本田CR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/289.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:32', NULL);
INSERT INTO `car_model` VALUES (1222, 6839, '哥瑞', 'http://pic1.jisuapi.cn/car/static/images/logo/300/290.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:42', NULL);
INSERT INTO `car_model` VALUES (1223, 6839, '杰德', 'http://pic1.jisuapi.cn/car/static/images/logo/300/291.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:55', NULL);
INSERT INTO `car_model` VALUES (1224, 6839, '思铂睿', 'http://pic1.jisuapi.cn/car/static/images/logo/300/292.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:55', NULL);
INSERT INTO `car_model` VALUES (1225, 6839, '思域', 'http://pic1.jisuapi.cn/car/static/images/logo/300/294.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:55', NULL);
INSERT INTO `car_model` VALUES (1226, 6839, '本田XR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/295.jpg', '2026-02-05 10:59:43', '2026-04-24 14:43:57', NULL);
INSERT INTO `car_model` VALUES (1227, 6839, '竞瑞', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33704.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:01', NULL);
INSERT INTO `car_model` VALUES (1228, 6839, '本田UR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33705.JPG', '2026-02-05 10:59:43', '2026-04-24 14:44:01', NULL);
INSERT INTO `car_model` VALUES (1229, 6839, '英仕派', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45686.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:17', NULL);
INSERT INTO `car_model` VALUES (1230, 6839, '享域', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47647.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:21', NULL);
INSERT INTO `car_model` VALUES (1231, 6839, 'LIFE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139350.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:21', NULL);
INSERT INTO `car_model` VALUES (1232, 6839, '本田HR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163955.png', '2026-02-05 10:59:43', '2026-04-24 14:44:21', NULL);
INSERT INTO `car_model` VALUES (1233, 6839, '奥德赛', 'http://pic1.jisuapi.cn/car/static/images/logo/300/297.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:48', NULL);
INSERT INTO `car_model` VALUES (1234, 6839, '缤智', 'http://pic1.jisuapi.cn/car/static/images/logo/300/298.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:48', NULL);
INSERT INTO `car_model` VALUES (1235, 6839, '飞度', 'http://pic1.jisuapi.cn/car/static/images/logo/300/299.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:49', NULL);
INSERT INTO `car_model` VALUES (1236, 6839, '锋范', 'http://pic1.jisuapi.cn/car/static/images/logo/300/300.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:49', NULL);
INSERT INTO `car_model` VALUES (1237, 6839, '歌诗图', 'http://pic1.jisuapi.cn/car/static/images/logo/300/302.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:49', NULL);
INSERT INTO `car_model` VALUES (1238, 6839, '凌派', 'http://pic1.jisuapi.cn/car/static/images/logo/300/303.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:49', NULL);
INSERT INTO `car_model` VALUES (1239, 6839, '雅阁', 'http://pic1.jisuapi.cn/car/static/images/logo/300/304.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:49', NULL);
INSERT INTO `car_model` VALUES (1240, 6839, '思迪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/305.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:52', NULL);
INSERT INTO `car_model` VALUES (1241, 6839, '冠道', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33706.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:52', NULL);
INSERT INTO `car_model` VALUES (1242, 6839, '皓影', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63813.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:53', NULL);
INSERT INTO `car_model` VALUES (1243, 6839, '型格', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147510.png', '2026-02-05 10:59:43', '2026-04-24 14:44:53', NULL);
INSERT INTO `car_model` VALUES (1244, 6839, 'ZR-V 致在', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161918.png', '2026-02-05 10:59:43', '2026-04-24 14:44:53', NULL);
INSERT INTO `car_model` VALUES (1245, 6839, '本田C', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161919.png', '2026-02-05 10:59:43', '2026-04-24 14:44:53', NULL);
INSERT INTO `car_model` VALUES (1246, 6839, '本田CR-Z', 'http://pic1.jisuapi.cn/car/static/images/logo/300/307.jpg', '2026-02-05 10:59:43', '2026-04-24 14:44:53', NULL);
INSERT INTO `car_model` VALUES (1247, 6839, '飞度(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/308.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1248, 6839, 'INSIGHT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/309.JPG', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1249, 6839, '奥德赛(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/312.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1250, 6839, '时韵', 'http://pic1.jisuapi.cn/car/static/images/logo/300/314.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1251, 6839, '雅阁(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/315.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1252, 6839, '元素', 'http://pic1.jisuapi.cn/car/static/images/logo/300/316.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1253, 6839, '本田CR-V(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/317.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:03', NULL);
INSERT INTO `car_model` VALUES (1254, 6839, '本田里程', 'http://pic1.jisuapi.cn/car/static/images/logo/300/318.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:04', NULL);
INSERT INTO `car_model` VALUES (1255, 6839, '思域(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/319.JPG', '2026-02-05 10:59:43', '2026-04-24 14:45:04', NULL);
INSERT INTO `car_model` VALUES (1256, 6839, '本田BR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49293.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:04', NULL);
INSERT INTO `car_model` VALUES (1257, 6839, 'Pilot', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63814.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:30', NULL);
INSERT INTO `car_model` VALUES (1258, 6839, 'Freed', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65637.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:30', NULL);
INSERT INTO `car_model` VALUES (1259, 6839, 'N-WGN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65638.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:30', NULL);
INSERT INTO `car_model` VALUES (1260, 6839, 'Shuttle', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65639.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:32', NULL);
INSERT INTO `car_model` VALUES (1261, 6839, '本田HR-V(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128205.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:32', NULL);
INSERT INTO `car_model` VALUES (1262, 6839, 'Passport', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128206.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:33', NULL);
INSERT INTO `car_model` VALUES (1263, 6839, 'Ridgeline', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128374.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:34', NULL);
INSERT INTO `car_model` VALUES (1264, 6839, 'N ONE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138995.jpg', '2026-02-05 10:59:43', '2026-04-24 14:45:34', NULL);
INSERT INTO `car_model` VALUES (1265, 6839, '本田S660', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143352.png', '2026-02-05 10:59:43', '2026-04-24 14:45:34', NULL);
INSERT INTO `car_model` VALUES (1266, 6839, '缤智(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143353.png', '2026-02-05 10:59:43', '2026-04-24 14:45:36', NULL);
INSERT INTO `car_model` VALUES (1267, 6839, '本田N7X', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145192.png', '2026-02-05 10:59:43', '2026-04-24 14:45:36', NULL);
INSERT INTO `car_model` VALUES (1268, 6839, '本田ZR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158102.png', '2026-02-05 10:59:43', '2026-04-24 14:45:36', NULL);
INSERT INTO `car_model` VALUES (1269, 6839, 'N-BOX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159413.PNG', '2026-02-05 10:59:43', '2026-04-24 14:45:36', NULL);
INSERT INTO `car_model` VALUES (1270, 6839, 'STEP WGN', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159414.png', '2026-02-05 10:59:43', '2026-04-24 14:45:37', NULL);
INSERT INTO `car_model` VALUES (1271, 6839, '本田NSX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159975.png', '2026-02-05 10:59:43', '2026-04-24 14:45:37', NULL);
INSERT INTO `car_model` VALUES (1272, 6839, 'Prelude', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159976.png', '2026-02-05 10:59:43', '2026-04-24 14:45:37', NULL);
INSERT INTO `car_model` VALUES (1273, 6839, '本田Urban', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161920.png', '2026-02-05 10:59:43', '2026-04-24 14:45:37', NULL);
INSERT INTO `car_model` VALUES (1274, 6839, '本田WR-V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161921.png', '2026-02-05 10:59:43', '2026-04-24 14:45:37', NULL);
INSERT INTO `car_model` VALUES (1275, 6839, 'CONCEPT V', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161922.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1276, 6839, 'CONCEPT D', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161923.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1277, 6839, 'Gear', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161924.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1278, 6839, 'P-NUT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161925.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1279, 6839, 'Small RS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161926.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1280, 6839, 'Step Bus', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161927.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1281, 6839, '本田FCV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161928.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1282, 6839, '本田S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161929.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1283, 6839, 'CONCEPT B', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161930.png', '2026-02-05 10:59:43', '2026-04-24 14:47:52', NULL);
INSERT INTO `car_model` VALUES (1284, 6839, '杰德(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161931.png', '2026-02-05 10:59:43', '2026-04-24 14:47:53', NULL);
INSERT INTO `car_model` VALUES (1285, 6839, 'Vision XS-1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161932.png', '2026-02-05 10:59:43', '2026-04-24 14:47:53', NULL);
INSERT INTO `car_model` VALUES (1286, 6839, '本田AC-X', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161933.png', '2026-02-05 10:59:43', '2026-04-24 14:47:53', NULL);
INSERT INTO `car_model` VALUES (1287, 6839, '本田FCX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161934.png', '2026-02-05 10:59:43', '2026-04-24 14:47:53', NULL);
INSERT INTO `car_model` VALUES (1288, 6839, '歌诗图(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161935.png', '2026-02-05 10:59:43', '2026-04-24 14:47:56', NULL);
INSERT INTO `car_model` VALUES (1289, 6839, 'Honda Design C 001', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161936.png', '2026-02-05 10:59:43', '2026-04-24 14:47:56', NULL);
INSERT INTO `car_model` VALUES (1290, 6839, 'CONCEPT M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161937.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1291, 6839, '本田HSV-010 GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161938.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1292, 6839, '本田S2000', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161939.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1293, 6839, '本田SUT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161940.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1294, 6839, '本田SUV RS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161941.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1295, 6839, 'Brio', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161942.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1296, 6839, '本田Amaze', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161944.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1297, 6839, '锋范(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161945.png', '2026-02-05 10:59:43', '2026-04-24 14:47:57', NULL);
INSERT INTO `car_model` VALUES (1298, 6839, 'ELEVATE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170001.png', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1299, 6839, '本田CR-V e:PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139351.jpg', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1300, 6839, '本田e:NS1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148272.png', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1301, 6839, '英仕派 e:PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169998.png', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1302, 6839, '本田e:NS2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169999.png', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1303, 6839, '本田e', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49295.jpg', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1304, 6839, 'CLARITY', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67121.jpg', '2026-02-05 10:59:43', '2026-04-24 14:47:58', NULL);
INSERT INTO `car_model` VALUES (1305, 6839, 'Honda SUV e:', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142990.png', '2026-02-05 10:59:43', '2026-04-24 14:48:03', NULL);
INSERT INTO `car_model` VALUES (1306, 6839, 'Honda SUV e：Prototype', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144928.png', '2026-02-05 10:59:43', '2026-04-24 14:48:03', NULL);
INSERT INTO `car_model` VALUES (1307, 6839, '本田e:N COUPE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148274.jpg', '2026-02-05 10:59:43', '2026-04-24 14:48:03', NULL);
INSERT INTO `car_model` VALUES (1308, 6839, '本田e:N GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148275.jpg', '2026-02-05 10:59:43', '2026-04-24 14:48:03', NULL);
INSERT INTO `car_model` VALUES (1309, 6839, '本田e:N SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148276.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1310, 6839, '本田e:Ny1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160864.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1311, 6839, '本田Urban EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161946.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1312, 6839, '飞度 纯电动 (进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161947.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1313, 6839, 'NeuV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161948.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1314, 6839, 'EV-Ster', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161949.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1315, 6839, 'Sports EV Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161950.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1316, 6839, 'Tomo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161951.png', '2026-02-05 10:59:43', '2026-04-24 14:48:04', NULL);
INSERT INTO `car_model` VALUES (1317, 6839, '本田Prologue', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161952.png', '2026-02-05 10:59:43', '2026-04-24 14:48:05', NULL);
INSERT INTO `car_model` VALUES (1318, 6839, 'Augmented Driving', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161953.png', '2026-02-05 10:59:43', '2026-04-24 14:48:05', NULL);
INSERT INTO `car_model` VALUES (1319, 6839, '本田e:N2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166128.png', '2026-02-05 10:59:43', '2026-04-24 14:48:05', NULL);
INSERT INTO `car_model` VALUES (1320, 6839, '本田N-Van', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167439.png', '2026-02-05 10:59:43', '2026-04-24 14:48:05', NULL);
INSERT INTO `car_model` VALUES (1321, 6839, 'S2000 EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172236.png', '2026-02-05 10:59:43', '2026-04-24 14:48:12', NULL);
INSERT INTO `car_model` VALUES (1322, 6839, '皓影 锐·混动e+', 'http://pic1.jisuapi.cn/car/static/images/logo/300/142989.jpg', '2026-02-05 10:59:43', '2026-04-24 14:48:12', NULL);
INSERT INTO `car_model` VALUES (1323, 6839, 'e:NP1 极湃1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148273.png', '2026-02-05 10:59:43', '2026-04-24 14:48:12', NULL);
INSERT INTO `car_model` VALUES (1324, 6839, '雅阁 e:PHEV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167438.png', '2026-02-05 10:59:43', '2026-04-24 14:48:13', NULL);
INSERT INTO `car_model` VALUES (1325, 6839, '本田e:NP2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170000.png', '2026-02-05 10:59:43', '2026-04-24 14:48:13', NULL);
INSERT INTO `car_model` VALUES (1326, 6840, '昂科拉', 'http://pic1.jisuapi.cn/car/static/images/logo/300/321.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:50', NULL);
INSERT INTO `car_model` VALUES (1327, 6840, '昂科威', 'http://pic1.jisuapi.cn/car/static/images/logo/300/322.png', '2026-02-05 10:59:43', '2026-04-24 14:53:50', NULL);
INSERT INTO `car_model` VALUES (1328, 6840, '别克GL8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/323.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:50', NULL);
INSERT INTO `car_model` VALUES (1329, 6840, '君威', 'http://pic1.jisuapi.cn/car/static/images/logo/300/324.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:50', NULL);
INSERT INTO `car_model` VALUES (1330, 6840, '君越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/325.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1331, 6840, '凯越', 'http://pic1.jisuapi.cn/car/static/images/logo/300/326.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1332, 6840, '林荫大道', 'http://pic1.jisuapi.cn/car/static/images/logo/300/327.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1333, 6840, '威朗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/329.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1334, 6840, '英朗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/330.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1335, 6840, '荣御', 'http://pic1.jisuapi.cn/car/static/images/logo/300/335.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1336, 6840, '别克GL6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40011.gif', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1337, 6840, '阅朗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41352.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1338, 6840, '昂科拉GX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48280.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1339, 6840, 'Enspire', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49296.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1340, 6840, '昂科旗', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63816.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1341, 6840, '新世纪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159979.png', '2026-02-05 10:59:43', '2026-04-24 14:53:51', NULL);
INSERT INTO `car_model` VALUES (1342, 6840, '昂扬', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163326.png', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1343, 6840, '世纪', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165486.png', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1344, 6840, '昂科拉PLUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167440.png', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1345, 6840, '昂科雷', 'http://pic1.jisuapi.cn/car/static/images/logo/300/338.JPG', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1346, 6840, '昂科威(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131254.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1347, 6840, '昂科拉(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/138875.jpg', '2026-02-05 10:59:43', '2026-04-24 14:53:52', NULL);
INSERT INTO `car_model` VALUES (1348, 6840, '君威(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159977.png', '2026-02-05 10:59:43', '2026-04-24 14:54:12', NULL);
INSERT INTO `car_model` VALUES (1349, 6840, '君越(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159978.png', '2026-02-05 10:59:43', '2026-04-24 14:54:12', NULL);
INSERT INTO `car_model` VALUES (1350, 6840, '昂科拉GX(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159980.png', '2026-02-05 10:59:43', '2026-04-24 14:54:12', NULL);
INSERT INTO `car_model` VALUES (1351, 6840, 'Anthem', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159981.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1352, 6840, 'Avenir', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159982.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1353, 6840, 'Avista', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159983.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1354, 6840, '别克Cascade', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159984.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1355, 6840, 'Business', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159985.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1356, 6840, 'Riviera', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159986.png', '2026-02-05 10:59:43', '2026-04-24 14:54:13', NULL);
INSERT INTO `car_model` VALUES (1357, 6840, 'Roadmaster', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159987.png', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1358, 6840, 'Specia', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159988.png', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1359, 6840, 'VERANO(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159989.png', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1360, 6840, 'VELITE 5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40010.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1361, 6840, '微蓝VELITE 6 纯电动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42114.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1362, 6840, '微蓝7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128167.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1363, 6840, '微蓝VELITE 6 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131881.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1364, 6840, 'Electra', 'http://pic1.jisuapi.cn/car/static/images/logo/300/139813.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:14', NULL);
INSERT INTO `car_model` VALUES (1365, 6840, '别克E4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161954.png', '2026-02-05 10:59:43', '2026-04-24 14:54:15', NULL);
INSERT INTO `car_model` VALUES (1366, 6840, '别克E5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166933.png', '2026-02-05 10:59:43', '2026-04-24 14:54:15', NULL);
INSERT INTO `car_model` VALUES (1367, 6840, '别克Smart Pod', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158104.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:15', NULL);
INSERT INTO `car_model` VALUES (1368, 6840, 'Wildcat EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161955.png', '2026-02-05 10:59:43', '2026-04-24 14:54:15', NULL);
INSERT INTO `car_model` VALUES (1369, 6841, '奔驰C级', 'https://tu.mianyazuju.com/2026/08/04/53dad49a-3ec0-42a0-bd38-7c9eab9efbd4.jpg', '2026-02-05 10:59:43', '2026-08-04 09:32:18', NULL);
INSERT INTO `car_model` VALUES (1370, 6841, '奔驰E级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/343.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1371, 6841, '奔驰GLA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/344.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1372, 6841, '奔驰GLC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/345.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1373, 6841, '奔驰GLK级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/346.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1374, 6841, '奔驰A级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44283.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1375, 6841, '奔驰GLB', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45689.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1376, 6841, '威霆', 'http://pic1.jisuapi.cn/car/static/images/logo/300/348.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1377, 6841, '凌特', 'http://pic1.jisuapi.cn/car/static/images/logo/300/349.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1378, 6841, '奔驰V级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/350.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:35', NULL);
INSERT INTO `car_model` VALUES (1379, 6841, '唯雅诺', 'http://pic1.jisuapi.cn/car/static/images/logo/300/351.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1380, 6841, '奔驰A级(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/353.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1381, 6841, '奔驰B级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/354.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1382, 6841, '奔驰C级(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/355.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1383, 6841, '奔驰CLA级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/357.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1384, 6841, '奔驰CLS级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/358.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1385, 6841, '奔驰E级(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/359.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1386, 6841, '奔驰G级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/361.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1387, 6841, '奔驰GLA(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/362.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:36', NULL);
INSERT INTO `car_model` VALUES (1388, 6841, '奔驰GLE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/363.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1389, 6841, '奔驰GL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/365.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1390, 6841, '奔驰GLK级(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/366.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1391, 6841, '奔驰GLS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/367.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1392, 6841, '奔驰M级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/368.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1393, 6841, '奔驰R级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/369.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1394, 6841, '凌特(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/370.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1395, 6841, '奔驰S级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/371.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1396, 6841, '奔驰SL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/372.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1397, 6841, '奔驰SLK级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/373.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1398, 6841, '威霆(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/374.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:37', NULL);
INSERT INTO `car_model` VALUES (1399, 6841, '唯雅诺(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/375.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1400, 6841, '奔驰GLC轿跑', 'http://pic1.jisuapi.cn/car/static/images/logo/300/376.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1401, 6841, '奔驰CL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/377.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1402, 6841, '奔驰CLK级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/380.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1403, 6841, 'Marco Polo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/381.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1404, 6841, '奔驰SLR级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/382.gif', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1405, 6841, '奔驰SLC级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33707.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1406, 6841, '奔驰X级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40012.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:38', NULL);
INSERT INTO `car_model` VALUES (1407, 6841, '奔驰GLB(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49298.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1408, 6841, '奔驰Citan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128849.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1409, 6841, '奔驰CSC级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128956.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1410, 6841, '奔驰SLA级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128957.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1411, 6841, '奔驰V级(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128958.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1412, 6841, 'Biome', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128959.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1413, 6841, 'Concept A Sedan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128960.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1414, 6841, 'Concept IAA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128961.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1415, 6841, 'Metris', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128962.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1416, 6841, 'Silver Arrow', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128963.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:39', NULL);
INSERT INTO `car_model` VALUES (1417, 6841, 'Sprinter', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128964.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1418, 6841, '乌尼莫克U5000 SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128965.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1419, 6841, '奔驰F 100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141924.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1420, 6841, '奔驰GLE轿跑', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145193.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1421, 6841, '奔驰GLC(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159991.png', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1422, 6841, '奔驰T级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159992.png', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1423, 6841, 'Coupe SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159993.png', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1424, 6841, '奔驰F 015', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161956.png', '2026-02-05 10:59:43', '2026-04-24 14:54:40', NULL);
INSERT INTO `car_model` VALUES (1425, 6841, '奔驰U级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161957.png', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1426, 6841, '奔驰CLE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163327.png', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1427, 6841, '奔驰O321H', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166934.png', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1428, 6841, '奔驰A级 AMG(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/384.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1429, 6841, '奔驰GT AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/385.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1430, 6841, '奔驰C级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/386.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1431, 6841, '奔驰CLA级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/387.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1432, 6841, '奔驰CLS级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/388.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1433, 6841, '奔驰G级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/389.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:41', NULL);
INSERT INTO `car_model` VALUES (1434, 6841, '奔驰GLA AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/390.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1435, 6841, '奔驰GLE AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/391.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1436, 6841, '奔驰GL级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/393.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1437, 6841, '奔驰GLS AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/394.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1438, 6841, '奔驰M级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/395.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1439, 6841, '奔驰S级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/396.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1440, 6841, '奔驰SL级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/397.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1441, 6841, '奔驰SLK级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/398.JPG', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1442, 6841, '奔驰SLS级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/399.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1443, 6841, '奔驰GLC AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/400.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:42', NULL);
INSERT INTO `car_model` VALUES (1444, 6841, '奔驰E级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/401.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1445, 6841, '奔驰GLB AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63820.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1446, 6841, '奔驰GLC轿跑 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145195.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1447, 6841, '奔驰GLE轿跑 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145196.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1448, 6841, '奔驰SLC AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159997.png', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1449, 6841, 'GT Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159998.png', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1450, 6841, 'Vision', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159999.png', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1451, 6841, '奔驰CLE AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166131.png', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1452, 6841, '迈巴赫S级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/403.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1453, 6841, '迈巴赫GLS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67123.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:43', NULL);
INSERT INTO `car_model` VALUES (1454, 6841, '迈巴赫G级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128981.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:44', NULL);
INSERT INTO `car_model` VALUES (1455, 6841, 'Vision Mercedes-Maybach 6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128982.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:44', NULL);
INSERT INTO `car_model` VALUES (1456, 6841, '至臻豪华概念车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128983.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1457, 6841, 'Project MAYBACH', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158926.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1458, 6841, '奔驰S级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40014.gif', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1459, 6841, '奔驰GLE 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42115.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1460, 6841, '奔驰A级 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63817.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1461, 6841, '奔驰B级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63818.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:45', NULL);
INSERT INTO `car_model` VALUES (1462, 6841, '奔驰GLC 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65642.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:46', NULL);
INSERT INTO `car_model` VALUES (1463, 6841, 'VISION AVTR', 'http://pic1.jisuapi.cn/car/static/images/logo/300/127675.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:46', NULL);
INSERT INTO `car_model` VALUES (1464, 6841, '奔驰CLA级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128496.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:47', NULL);
INSERT INTO `car_model` VALUES (1465, 6841, '奔驰E级 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128497.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:47', NULL);
INSERT INTO `car_model` VALUES (1466, 6841, '奔驰C级 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128966.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:47', NULL);
INSERT INTO `car_model` VALUES (1467, 6841, '奔驰F015', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128967.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:47', NULL);
INSERT INTO `car_model` VALUES (1468, 6841, '奔驰F125', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128968.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:47', NULL);
INSERT INTO `car_model` VALUES (1469, 6841, '奔驰F800', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128969.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:48', NULL);
INSERT INTO `car_model` VALUES (1470, 6841, 'BlueZero', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128970.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:48', NULL);
INSERT INTO `car_model` VALUES (1471, 6841, 'Ener-G-Force', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128971.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:48', NULL);
INSERT INTO `car_model` VALUES (1472, 6841, 'G-Code', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128973.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:48', NULL);
INSERT INTO `car_model` VALUES (1473, 6841, 'Sprinter 纯电动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128975.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:49', NULL);
INSERT INTO `car_model` VALUES (1474, 6841, 'Vision Mercedes Simplex', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128976.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:49', NULL);
INSERT INTO `car_model` VALUES (1475, 6841, 'Vision Tokyo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128977.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:49', NULL);
INSERT INTO `car_model` VALUES (1476, 6841, 'Vision URBANETIC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128978.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:49', NULL);
INSERT INTO `car_model` VALUES (1477, 6841, 'Vision Van', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128979.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:49', NULL);
INSERT INTO `car_model` VALUES (1478, 6841, '威霆 纯电动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128980.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:50', NULL);
INSERT INTO `car_model` VALUES (1479, 6841, '奔驰GLE轿跑 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145194.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:51', NULL);
INSERT INTO `car_model` VALUES (1480, 6841, 'Aesthetics Progressive Luxury', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159994.png', '2026-02-05 10:59:43', '2026-04-24 14:54:51', NULL);
INSERT INTO `car_model` VALUES (1481, 6841, '奔驰eCitan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159995.png', '2026-02-05 10:59:43', '2026-04-24 14:54:51', NULL);
INSERT INTO `car_model` VALUES (1482, 6841, '奔驰GLA 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159996.png', '2026-02-05 10:59:43', '2026-04-24 14:54:51', NULL);
INSERT INTO `car_model` VALUES (1483, 6841, 'Project SMNR', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166130.png', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1484, 6841, '奔驰GLC轿跑 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/169087.png', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1485, 6841, 'Vision One-Eleven', 'http://pic1.jisuapi.cn/car/static/images/logo/300/171599.png', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1486, 6841, '奔驰CLE 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172237.png', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1487, 6841, '奔驰A级 AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48282.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1488, 6841, '奔驰E级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49297.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1489, 6841, '奔驰C级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128955.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:52', NULL);
INSERT INTO `car_model` VALUES (1490, 6841, '奔驰GLC 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168442.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1491, 6841, 'AMG ONE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130329.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1492, 6841, '奔驰EQS AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146665.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1493, 6841, '奔驰GT AMG 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146666.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1494, 6841, '奔驰EQE AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160000.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1495, 6841, 'Vision AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161959.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1496, 6841, '奔驰C级 AMG 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165487.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1497, 6841, '奔驰EQE SUV AMG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166132.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1498, 6841, '奔驰S级 AMG 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166935.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1499, 6841, '奔驰E级 AMG 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167441.png', '2026-02-05 10:59:43', '2026-04-24 14:54:53', NULL);
INSERT INTO `car_model` VALUES (1500, 6841, '奔驰GLC AMG 新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/172238.png', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1501, 6841, '奔驰EQC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45690.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1502, 6841, '奔驰EQA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144931.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1503, 6841, '奔驰EQB', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144932.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1504, 6841, '奔驰EQE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/159990.png', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1505, 6841, '奔驰EQE SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166129.png', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1506, 6841, '奔驰EQC(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49299.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1507, 6841, '奔驰EQE(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49300.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1508, 6841, '奔驰EQV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63819.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1509, 6841, '奔驰EQB(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65640.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:54', NULL);
INSERT INTO `car_model` VALUES (1510, 6841, '奔驰EQS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65641.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1511, 6841, '奔驰EQA(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67122.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1512, 6841, 'EQ Silver Arrow', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128972.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1513, 6841, 'Generation EQ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128974.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1514, 6841, '奔驰EQT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144934.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1515, 6841, '奔驰VISION EQXX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146108.png', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1516, 6841, '奔驰EQG', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146667.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1517, 6841, '奔驰EQE SUV(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148277.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:55', NULL);
INSERT INTO `car_model` VALUES (1518, 6841, '奔驰EQS SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161958.png', '2026-02-05 10:59:43', '2026-04-24 14:54:56', NULL);
INSERT INTO `car_model` VALUES (1519, 6841, '迈巴赫EQS SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161961.jpg', '2026-02-05 10:59:43', '2026-04-24 14:54:56', NULL);
INSERT INTO `car_model` VALUES (1520, 6841, '迈巴赫S级 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168444.png', '2026-02-05 10:59:43', '2026-04-24 14:54:56', NULL);
INSERT INTO `car_model` VALUES (1521, 6842, '宝马2系旅行车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/405.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:30', NULL);
INSERT INTO `car_model` VALUES (1522, 6842, '宝马3系', 'https://tu.mianyazuju.com/2026/08/04/dd372a13-a8d4-4c81-9892-a5cafceea8fb.jpg', '2026-02-05 10:59:43', '2026-08-04 09:32:21', NULL);
INSERT INTO `car_model` VALUES (1523, 6842, '宝马5系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/407.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:30', NULL);
INSERT INTO `car_model` VALUES (1524, 6842, '宝马X1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/408.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1525, 6842, '宝马1系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33708.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1526, 6842, '宝马X3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42116.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1527, 6842, '宝马X2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49301.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1528, 6842, '宝马X5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158927.png', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1529, 6842, '宝马1系(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/410.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1530, 6842, '宝马2系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/411.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1531, 6842, '宝马3系(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/414.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1532, 6842, '宝马3系GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/415.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1533, 6842, '宝马4系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/417.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1534, 6842, '宝马5系(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/418.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1535, 6842, '宝马5系GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/419.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:31', NULL);
INSERT INTO `car_model` VALUES (1536, 6842, '宝马6系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/421.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1537, 6842, '宝马7系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/422.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1538, 6842, '宝马X3(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/425.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1539, 6842, '宝马X4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/426.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1540, 6842, '宝马X5(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/427.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1541, 6842, '宝马X6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/428.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1542, 6842, '宝马Z4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/429.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1543, 6842, '宝马X1(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/430.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1544, 6842, '宝马Z3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/431.gif', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1545, 6842, '宝马Z8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/432.gif', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1546, 6842, '宝马8系', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40018.gif', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1547, 6842, '宝马X7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40019.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1548, 6842, '宝马X2(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41912.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:32', NULL);
INSERT INTO `car_model` VALUES (1549, 6842, '宝马6系GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42117.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1550, 6842, '2002 Hommage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128796.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1551, 6842, 'Active Tourer', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128798.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1552, 6842, '宝马GINA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128799.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1553, 6842, '宝马X7皮卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128800.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1554, 6842, 'Compact Sedan', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128801.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1555, 6842, 'ConnectedDrive', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128802.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1556, 6842, 'Garmisch', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128803.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1557, 6842, 'Gran Lusso', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128804.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1558, 6842, 'Isetta', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128805.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1559, 6842, 'Vision Future Luxury', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128806.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1560, 6842, 'VISION NEXT 100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128807.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1561, 6842, 'Zagato Coupe', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128808.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1562, 6842, '宝马2系旅行车(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128809.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:33', NULL);
INSERT INTO `car_model` VALUES (1563, 6842, '宝马2系多功能旅行车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128984.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1564, 6842, '宝马328 Hommage', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144935.png', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1565, 6842, '宝马1802', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147511.png', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1566, 6842, '宝马Touring Coupe', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170002.png', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1567, 6842, '宝马1系M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/434.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1568, 6842, '宝马M3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/435.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1569, 6842, '宝马M4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/436.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1570, 6842, '宝马M5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/437.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1571, 6842, '宝马M6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/438.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1572, 6842, '宝马X5 M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/439.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1573, 6842, '宝马X6 M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/440.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1574, 6842, '宝马M2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/441.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:34', NULL);
INSERT INTO `car_model` VALUES (1575, 6842, '宝马M8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41213.gif', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1576, 6842, '宝马X3 M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47648.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1577, 6842, '宝马X4 M', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47649.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1578, 6842, '宝马3.0 CSL', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128797.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1579, 6842, '宝马M1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128810.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1580, 6842, '宝马M Hybrid V8 ', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163328.png', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1581, 6842, '宝马5系 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40016.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1582, 6842, '宝马X1 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40017.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1583, 6842, '宝马iX3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130821.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1584, 6842, '宝马i3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158928.png', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1585, 6842, '宝马iX1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167442.png', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1586, 6842, '宝马i3(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/423.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1587, 6842, '宝马i8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/424.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:35', NULL);
INSERT INTO `car_model` VALUES (1588, 6842, '宝马7系 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40021.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1589, 6842, '宝马X5 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40022.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1590, 6842, '宝马iX3(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48284.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1591, 6842, '宝马iX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49302.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1592, 6842, '宝马3系 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63821.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1593, 6842, '宝马5系 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63822.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1594, 6842, '宝马X3 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66534.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1595, 6842, '宝马i4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67124.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1596, 6842, '宝马X2 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128168.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1597, 6842, '宝马2系旅行车 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128811.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1598, 6842, '宝马X1 插电混动(进口)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128812.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1599, 6842, '宝马X7 插电混动', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128813.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1600, 6842, 'EfficientDynamics', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128814.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1601, 6842, 'i Vision Dynamics', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128816.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:36', NULL);
INSERT INTO `car_model` VALUES (1602, 6842, 'i Vision Future Interaction', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128817.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1603, 6842, 'VISION M NEXT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128818.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1604, 6842, '宝马iX5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147512.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1605, 6842, 'BMW i Vision Circular', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147513.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1606, 6842, '宝马i7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158105.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1607, 6842, '宝马i5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/158106.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1608, 6842, '宝马iX1(海外)', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160002.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1609, 6842, '宝马1602', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165488.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1610, 6842, '宝马iX2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166936.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1611, 6842, '宝马i Vision Dee', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167443.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1612, 6842, '宝马XM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161963.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1613, 6842, '宝马M5新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/166133.png', '2026-02-05 10:59:43', '2026-04-24 14:58:37', NULL);
INSERT INTO `car_model` VALUES (1614, 6843, '比亚迪F0', 'http://pic1.jisuapi.cn/car/static/images/logo/300/445.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:43', NULL);
INSERT INTO `car_model` VALUES (1615, 6843, '比亚迪F3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/446.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1616, 6843, '比亚迪G3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/448.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1617, 6843, '比亚迪G5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/449.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1618, 6843, '比亚迪G6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/450.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1619, 6843, '比亚迪L3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/451.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1620, 6843, '比亚迪M6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/452.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1621, 6843, '宋', 'http://pic1.jisuapi.cn/car/static/images/logo/300/454.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1622, 6843, '比亚迪S6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/455.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1623, 6843, '比亚迪S7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/456.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1624, 6843, '速锐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/457.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1625, 6843, '思锐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/458.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1626, 6843, '元', 'http://pic1.jisuapi.cn/car/static/images/logo/300/462.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:44', NULL);
INSERT INTO `car_model` VALUES (1627, 6843, '比亚迪F6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/464.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1628, 6843, '福莱尔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/465.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1629, 6843, '比亚迪S8', 'http://pic1.jisuapi.cn/car/static/images/logo/300/467.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1630, 6843, '宋MAX', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40023.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1631, 6843, '唐', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44284.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1632, 6843, '秦Pro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45691.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1633, 6843, '宋Pro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48285.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1634, 6843, '秦', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63823.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1635, 6843, '宋PLUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/131061.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1636, 6843, '比亚迪F3R', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160003.png', '2026-02-05 10:59:43', '2026-04-24 14:58:45', NULL);
INSERT INTO `car_model` VALUES (1637, 6843, '比亚迪G3R', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160004.png', '2026-02-05 10:59:43', '2026-04-24 14:58:46', NULL);
INSERT INTO `car_model` VALUES (1638, 6843, '比亚迪e5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/443.jpg', '2026-02-05 10:59:43', '2026-04-24 14:58:46', NULL);
INSERT INTO `car_model` VALUES (1639, 6843, '比亚迪e6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/444.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:08', NULL);
INSERT INTO `car_model` VALUES (1640, 6843, '比亚迪F3新能源', 'https://tu.mianyazuju.com/2026/08/04/fd37bb48-ab76-4953-9849-01652c129747.jpg', '2026-02-05 10:59:43', '2026-08-04 09:32:22', NULL);
INSERT INTO `car_model` VALUES (1641, 6843, '秦新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33710.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:08', NULL);
INSERT INTO `car_model` VALUES (1642, 6843, '宋新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40026.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:08', NULL);
INSERT INTO `car_model` VALUES (1643, 6843, '元新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44285.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1644, 6843, '宋MAX新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45406.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1645, 6843, '秦Pro新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45693.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1646, 6843, '唐新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45694.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1647, 6843, '比亚迪e1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48286.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1648, 6843, '比亚迪e2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48287.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1649, 6843, '比亚迪S2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48288.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1650, 6843, '宋Pro新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48291.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1651, 6843, '比亚迪e-SEED GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49303.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1652, 6843, '比亚迪e3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63824.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1653, 6843, '比亚迪T3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63825.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1654, 6843, '商', 'http://pic1.jisuapi.cn/car/static/images/logo/300/65643.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1655, 6843, '汉', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67125.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:09', NULL);
INSERT INTO `car_model` VALUES (1656, 6843, '比亚迪D1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132325.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1657, 6843, '比亚迪e9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140638.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1658, 6843, '秦PLUS新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140712.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1659, 6843, '宋PLUS新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141925.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1660, 6843, '元Pro', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143355.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1661, 6843, '比亚迪V3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/143356.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1662, 6843, '比亚迪X DREAM', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144936.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:10', NULL);
INSERT INTO `car_model` VALUES (1663, 6843, '海豚', 'http://pic1.jisuapi.cn/car/static/images/logo/300/144937.jpg', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1664, 6843, '元PLUS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146109.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1665, 6843, '驱逐舰05', 'http://pic1.jisuapi.cn/car/static/images/logo/300/146668.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1666, 6843, '海豹', 'http://pic1.jisuapi.cn/car/static/images/logo/300/147514.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1667, 6843, '比亚迪C6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160005.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1668, 6843, '比亚迪E-SEED', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160006.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1669, 6843, '比亚迪S6新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160007.png', '2026-02-05 10:59:43', '2026-04-24 14:59:11', NULL);
INSERT INTO `car_model` VALUES (1670, 6843, '王朝概念车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160008.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1671, 6843, '护卫舰07', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160865.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1672, 6843, '海鸥', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161964.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1673, 6843, '护卫舰05', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163329.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1674, 6843, '海狮', 'http://pic1.jisuapi.cn/car/static/images/logo/300/163956.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1675, 6843, '混动皮卡', 'http://pic1.jisuapi.cn/car/static/images/logo/300/167444.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1676, 6843, '宋L', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170003.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1677, 6843, '海豹DM-i', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170004.png', '2026-02-05 10:59:43', '2026-04-24 14:59:14', NULL);
INSERT INTO `car_model` VALUES (1678, 6844, '百智大熊', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164519.png', '2026-02-05 10:59:43', '2026-04-24 14:59:40', NULL);
INSERT INTO `car_model` VALUES (1679, 6844, '百智大猫', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164520.png', '2026-02-05 10:59:43', '2026-04-24 14:59:53', NULL);
INSERT INTO `car_model` VALUES (1680, 6845, 'Bremach 4×4 SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164764.jpg', '2026-02-05 10:59:43', '2026-04-24 15:00:13', NULL);
INSERT INTO `car_model` VALUES (1681, 6846, 'BAO GX5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164522.png', '2026-02-05 10:59:43', '2026-04-24 15:00:21', NULL);
INSERT INTO `car_model` VALUES (1682, 6847, 'Apollo RT6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164524.png', '2026-02-05 10:59:43', '2026-04-24 15:00:53', NULL);
INSERT INTO `car_model` VALUES (1683, 6848, '兴运', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148365.jpg', '2026-02-05 10:59:43', '2026-04-24 15:01:17', NULL);
INSERT INTO `car_model` VALUES (1684, 6849, 'IoT Shuttle', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148363.jpg', '2026-02-05 10:59:43', '2026-04-24 15:01:35', NULL);
INSERT INTO `car_model` VALUES (1685, 6850, '比克兴熠', 'http://pic1.jisuapi.cn/car/static/images/logo/300/148361.jpg', '2026-02-05 10:59:43', '2026-04-24 15:01:53', NULL);
INSERT INTO `car_model` VALUES (1686, 6851, '威航', 'http://pic1.jisuapi.cn/car/static/images/logo/300/590.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:07', NULL);
INSERT INTO `car_model` VALUES (1687, 6851, 'Divo', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45702.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1688, 6851, 'Chiron', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47650.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1689, 6851, 'Galibier', 'http://pic1.jisuapi.cn/car/static/images/logo/300/47651.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1690, 6851, 'Centodieci', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63829.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1691, 6851, '布加迪Atlantic', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128209.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1692, 6851, '布加迪Vision GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129737.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:37', NULL);
INSERT INTO `car_model` VALUES (1693, 6851, 'La Voiture Noire', 'http://pic1.jisuapi.cn/car/static/images/logo/300/129738.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:38', NULL);
INSERT INTO `car_model` VALUES (1694, 6851, 'Bolide', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140332.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:39', NULL);
INSERT INTO `car_model` VALUES (1695, 6851, 'Type 59 Sports', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161981.png', '2026-02-05 10:59:43', '2026-04-24 15:04:40', NULL);
INSERT INTO `car_model` VALUES (1696, 6851, 'Type 57 Roadster Grand Raid', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164724.png', '2026-02-05 10:59:43', '2026-04-24 15:04:41', NULL);
INSERT INTO `car_model` VALUES (1697, 6851, 'W16 Mistral', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164725.png', '2026-02-05 10:59:43', '2026-04-24 15:04:41', NULL);
INSERT INTO `car_model` VALUES (1698, 6852, '比速M3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33851.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:59', NULL);
INSERT INTO `car_model` VALUES (1699, 6852, '比速T3', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33852.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:59', NULL);
INSERT INTO `car_model` VALUES (1700, 6852, '比速T5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40169.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:59', NULL);
INSERT INTO `car_model` VALUES (1701, 6852, '比速T7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/44304.jpg', '2026-02-05 10:59:43', '2026-04-24 15:02:59', NULL);
INSERT INTO `car_model` VALUES (1702, 6852, '比速T Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161292.png', '2026-02-05 10:59:43', '2026-04-24 15:03:00', NULL);
INSERT INTO `car_model` VALUES (1703, 6853, '博速CLS级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/593.JPG', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1704, 6853, '博速G级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/594.jpg', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1705, 6853, '博速M级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/596.JPG', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1706, 6853, '博速S级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/597.JPG', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1707, 6853, '博速SLK级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/598.jpg', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1708, 6853, '博速C级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/599.jpg', '2026-02-05 10:59:43', '2026-04-24 15:03:11', NULL);
INSERT INTO `car_model` VALUES (1709, 6853, 'smart forfour', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67769.jpg', '2026-02-05 10:59:43', '2026-04-24 15:03:53', NULL);
INSERT INTO `car_model` VALUES (1710, 6853, '博速A级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128554.jpg', '2026-02-05 10:59:43', '2026-04-24 15:03:57', NULL);
INSERT INTO `car_model` VALUES (1711, 6853, '博速B级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128555.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:03', NULL);
INSERT INTO `car_model` VALUES (1712, 6853, '博速E级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128556.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:03', NULL);
INSERT INTO `car_model` VALUES (1713, 6853, '博速GLA', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128557.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:03', NULL);
INSERT INTO `car_model` VALUES (1714, 6853, '博速GLC', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128558.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:03', NULL);
INSERT INTO `car_model` VALUES (1715, 6853, '博速GLE', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128559.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1716, 6853, '博速GLS', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128560.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1717, 6853, '博速GT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128561.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1718, 6853, '博速V级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128562.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1719, 6853, '博速X级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128563.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1720, 6853, '博速CL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128758.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1721, 6853, '博速SL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128759.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1722, 6853, '博速SLS级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128762.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1723, 6853, '博速GLB', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132326.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1724, 6853, '博速GL级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160892.png', '2026-02-05 10:59:43', '2026-04-24 15:04:04', NULL);
INSERT INTO `car_model` VALUES (1725, 6853, '博速600', 'http://pic1.jisuapi.cn/car/static/images/logo/300/165490.png', '2026-02-05 10:59:43', '2026-04-24 15:04:05', NULL);
INSERT INTO `car_model` VALUES (1726, 6853, '博速保时捷911', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170009.png', '2026-02-05 10:59:43', '2026-04-24 15:04:05', NULL);
INSERT INTO `car_model` VALUES (1727, 6853, '博速EQC级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/128499.jpg', '2026-02-05 10:59:43', '2026-04-24 15:04:05', NULL);
INSERT INTO `car_model` VALUES (1728, 6853, '博速smart fortwo新能源', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160893.png', '2026-02-05 10:59:43', '2026-04-24 15:04:22', NULL);
INSERT INTO `car_model` VALUES (1729, 6853, '博速EQS级', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164726.png', '2026-02-05 10:59:43', '2026-04-24 15:04:22', NULL);
INSERT INTO `car_model` VALUES (1730, 6854, '福瑞达', 'http://pic1.jisuapi.cn/car/static/images/logo/300/688.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:03', NULL);
INSERT INTO `car_model` VALUES (1731, 6854, '北汽昌河M50S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/690.JPG', '2026-02-05 10:59:43', '2026-04-24 15:05:03', NULL);
INSERT INTO `car_model` VALUES (1732, 6854, '北汽昌河Q25', 'http://pic1.jisuapi.cn/car/static/images/logo/300/691.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:04', NULL);
INSERT INTO `car_model` VALUES (1733, 6854, '爱迪尔', 'http://pic1.jisuapi.cn/car/static/images/logo/300/692.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:10', NULL);
INSERT INTO `car_model` VALUES (1734, 6854, '福瑞达K22', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33730.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:10', NULL);
INSERT INTO `car_model` VALUES (1735, 6854, '北汽昌河M70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33731.JPG', '2026-02-05 10:59:43', '2026-04-24 15:05:10', NULL);
INSERT INTO `car_model` VALUES (1736, 6854, '北汽昌河Q35', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33732.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:11', NULL);
INSERT INTO `car_model` VALUES (1737, 6854, '北汽昌河A6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/41357.gif', '2026-02-05 10:59:43', '2026-04-24 15:05:11', NULL);
INSERT INTO `car_model` VALUES (1738, 6854, '北汽昌河Q7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42129.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:11', NULL);
INSERT INTO `car_model` VALUES (1739, 6854, '福瑞达K21', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45412.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:20', NULL);
INSERT INTO `car_model` VALUES (1740, 6854, '昌河北斗星', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48303.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:20', NULL);
INSERT INTO `car_model` VALUES (1741, 6854, '北汽昌河M60', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63834.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:20', NULL);
INSERT INTO `car_model` VALUES (1742, 6854, '海象', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67752.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:20', NULL);
INSERT INTO `car_model` VALUES (1743, 6854, '昌河北斗星X5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/130332.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:20', NULL);
INSERT INTO `car_model` VALUES (1744, 6854, '福瑞达K11S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140639.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:32', NULL);
INSERT INTO `car_model` VALUES (1745, 6854, '福瑞达K12S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140640.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:33', NULL);
INSERT INTO `car_model` VALUES (1746, 6854, '福运', 'http://pic1.jisuapi.cn/car/static/images/logo/300/161991.png', '2026-02-05 10:59:43', '2026-04-24 15:05:35', NULL);
INSERT INTO `car_model` VALUES (1747, 6854, '北斗星X5E', 'http://pic1.jisuapi.cn/car/static/images/logo/300/40042.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:36', NULL);
INSERT INTO `car_model` VALUES (1748, 6854, '北汽EV2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/50736.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:36', NULL);
INSERT INTO `car_model` VALUES (1749, 6854, '北汽EV5', 'http://pic1.jisuapi.cn/car/static/images/logo/300/63835.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:37', NULL);
INSERT INTO `car_model` VALUES (1750, 6854, '北斗星EC100', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66538.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:37', NULL);
INSERT INTO `car_model` VALUES (1751, 6855, '奔腾B30', 'http://pic1.jisuapi.cn/car/static/images/logo/300/545.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:59', NULL);
INSERT INTO `car_model` VALUES (1752, 6855, '奔腾B50', 'http://pic1.jisuapi.cn/car/static/images/logo/300/546.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:59', NULL);
INSERT INTO `car_model` VALUES (1753, 6855, '奔腾B70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/547.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:59', NULL);
INSERT INTO `car_model` VALUES (1754, 6855, '奔腾B90', 'http://pic1.jisuapi.cn/car/static/images/logo/300/548.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:59', NULL);
INSERT INTO `car_model` VALUES (1755, 6855, '奔腾X80', 'http://pic1.jisuapi.cn/car/static/images/logo/300/549.jpg', '2026-02-05 10:59:43', '2026-04-24 15:05:59', NULL);
INSERT INTO `car_model` VALUES (1756, 6855, '奔腾X40', 'http://pic1.jisuapi.cn/car/static/images/logo/300/33720.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:00', NULL);
INSERT INTO `car_model` VALUES (1757, 6855, '奔腾T77', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45408.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:00', NULL);
INSERT INTO `car_model` VALUES (1758, 6855, '奔腾T33', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49307.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:00', NULL);
INSERT INTO `car_model` VALUES (1759, 6855, '奔腾T99', 'http://pic1.jisuapi.cn/car/static/images/logo/300/49308.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:00', NULL);
INSERT INTO `car_model` VALUES (1760, 6855, 'B²-Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/132038.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:00', NULL);
INSERT INTO `car_model` VALUES (1761, 6855, '奔腾T55', 'http://pic1.jisuapi.cn/car/static/images/logo/300/140501.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:02', NULL);
INSERT INTO `car_model` VALUES (1762, 6855, '奔腾B70S', 'http://pic1.jisuapi.cn/car/static/images/logo/300/145199.png', '2026-02-05 10:59:43', '2026-04-24 15:06:03', NULL);
INSERT INTO `car_model` VALUES (1763, 6855, '奔腾E2 Concept', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160015.png', '2026-02-05 10:59:43', '2026-04-24 15:06:03', NULL);
INSERT INTO `car_model` VALUES (1764, 6855, '奔腾X4', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160016.png', '2026-02-05 10:59:43', '2026-04-24 15:06:03', NULL);
INSERT INTO `car_model` VALUES (1765, 6855, '奔腾X6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160017.png', '2026-02-05 10:59:43', '2026-04-24 15:06:03', NULL);
INSERT INTO `car_model` VALUES (1766, 6855, '奔腾X70', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160018.png', '2026-02-05 10:59:43', '2026-04-24 15:06:03', NULL);
INSERT INTO `car_model` VALUES (1767, 6855, '奔腾M9', 'http://pic1.jisuapi.cn/car/static/images/logo/300/164722.png', '2026-02-05 10:59:43', '2026-04-24 15:06:04', NULL);
INSERT INTO `car_model` VALUES (1768, 6855, '奔腾T90', 'http://pic1.jisuapi.cn/car/static/images/logo/300/168446.png', '2026-02-05 10:59:43', '2026-04-24 15:06:04', NULL);
INSERT INTO `car_model` VALUES (1769, 6855, '奔腾B30 EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/42124.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:05', NULL);
INSERT INTO `car_model` VALUES (1770, 6855, '奔腾X40 EV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/45699.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:05', NULL);
INSERT INTO `car_model` VALUES (1771, 6855, '奔腾E01', 'http://pic1.jisuapi.cn/car/static/images/logo/300/66536.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:05', NULL);
INSERT INTO `car_model` VALUES (1772, 6855, '奔腾NAT', 'http://pic1.jisuapi.cn/car/static/images/logo/300/141926.png', '2026-02-05 10:59:43', '2026-04-24 15:06:05', NULL);
INSERT INTO `car_model` VALUES (1773, 6855, '奔腾概念轿车', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160019.png', '2026-02-05 10:59:43', '2026-04-24 15:06:06', NULL);
INSERT INTO `car_model` VALUES (1774, 6855, '奔腾概念SUV', 'http://pic1.jisuapi.cn/car/static/images/logo/300/160020.png', '2026-02-05 10:59:43', '2026-04-24 15:06:06', NULL);
INSERT INTO `car_model` VALUES (1775, 6855, '奔腾小马', 'http://pic1.jisuapi.cn/car/static/images/logo/300/170008.png', '2026-02-05 10:59:43', '2026-04-24 15:06:06', NULL);
INSERT INTO `car_model` VALUES (1776, 6856, 'Bollinger B1', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67156.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:10', NULL);
INSERT INTO `car_model` VALUES (1777, 6856, 'Bollinger B2', 'http://pic1.jisuapi.cn/car/static/images/logo/300/67157.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:11', NULL);
INSERT INTO `car_model` VALUES (1778, 6857, '博郡iV6', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48383.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:16', NULL);
INSERT INTO `car_model` VALUES (1779, 6857, '博郡iV7', 'http://pic1.jisuapi.cn/car/static/images/logo/300/48384.jpg', '2026-02-05 10:59:43', '2026-04-24 15:06:17', NULL);
INSERT INTO `car_model` VALUES (1781, 7030, '1.5T勇为版', 'https://huoyun.xianmaxiong.com/file/uploadPath/2024/01/17/43202fe9d8e344313fcd7a8ece2e83b8.jpg', '2026-02-05 10:59:43', '2026-04-24 15:07:01', NULL);

-- ----------------------------
-- Table structure for car_order
-- ----------------------------
DROP TABLE IF EXISTS `car_order`;
CREATE TABLE `car_order`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '订单编号（唯一）',
  `order_type` tinyint(0) NULL DEFAULT 1 COMMENT '订单类型：1-租车，2-延时',
  `order_status` tinyint(0) NULL DEFAULT 1 COMMENT '订单状态：1-待支付...9-审核未通过',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `shop_id` bigint(0) NOT NULL COMMENT '商户ID',
  `car_info_id` bigint(0) NOT NULL COMMENT '车辆ID',
  `coupon_id` bigint(0) NULL DEFAULT NULL COMMENT '使用的优惠券ID',
  `take_time` datetime(0) NULL DEFAULT NULL COMMENT '取车时间',
  `back_time` datetime(0) NULL DEFAULT NULL COMMENT '还车时间',
  `take_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '取车地址',
  `back_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '还车地址',
  `lease_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '租赁费用',
  `service_charge_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '服务费',
  `price` decimal(12, 2) NULL DEFAULT NULL COMMENT '总原价',
  `actual_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '实付金额',
  `deposit_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '押金金额',
  `violation_rule_deposit_price` decimal(12, 2) NULL DEFAULT NULL COMMENT '违章押金',
  `pay_type` tinyint(0) NULL DEFAULT NULL COMMENT '支付方式',
  `pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付时间',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `old_order_id` bigint(0) NULL DEFAULT NULL COMMENT '原订单ID（用于续租）',
  `user_info_id` bigint(0) NULL DEFAULT NULL COMMENT '用车人信息id',
  `renter_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用车人姓名',
  `renter_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用车人手机号',
  `renter_identity` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用车人身份证号',
  `contract_url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '合同上传路径',
  `fine_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '违章的金额',
  `fine_url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '违章信息图片',
  `is_approval` int(0) NULL DEFAULT NULL COMMENT '审核是否通过：1通过 2拒绝  3待审核',
  `update_take_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '修改的取车地址',
  `update_back_address` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '修改的还车地址',
  `take_lng` double(10, 6) NULL DEFAULT NULL COMMENT '取车经度',
  `take_lat` double(10, 6) NULL DEFAULT NULL COMMENT '取车纬度',
  `update_take_lng` double(10, 6) NULL DEFAULT NULL COMMENT '修改的取车经度',
  `update_take_lat` double(10, 6) NULL DEFAULT NULL COMMENT '修改的取车纬度',
  `back_lng` double(10, 6) NULL DEFAULT NULL COMMENT '还车经度',
  `back_lat` double(10, 6) NULL DEFAULT NULL COMMENT '还车纬度',
  `update_back_lng` double(10, 6) NULL DEFAULT NULL COMMENT '修改还车的经度',
  `update_back_lat` double(10, 6) NULL DEFAULT NULL COMMENT '修改还车的纬度',
  `deduct_deposit` decimal(10, 2) NULL DEFAULT NULL COMMENT '扣除的押金',
  `rent_days` int(0) NULL DEFAULT NULL COMMENT '租借天数',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '审核备注',
  `user_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户邮箱',
  `is_back` int(0) NULL DEFAULT 2 COMMENT '是否异地还车：1是 2否',
  `is_take` int(0) NULL DEFAULT 2 COMMENT '是否上门取送：1是 2否',
  `order_is_pay` int(0) NULL DEFAULT 2 COMMENT '是否支付：1是 2否',
  `is_comment` int(0) NULL DEFAULT 2 COMMENT '是否评论：1是 2否',
  `is_invoice` int(0) NULL DEFAULT 1 COMMENT '是否开票 1=未开票 2=开票中 3=已开票',
  `shop_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店铺名称',
  `brand_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '车的品牌名称',
  `model_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '车型名称',
  `coupon_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `platform_commission` decimal(10, 2) NULL DEFAULT NULL COMMENT '平台获取的佣金',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `order_no`(`order_no`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 91 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_order
-- ----------------------------

-- ----------------------------
-- Table structure for car_shop
-- ----------------------------
DROP TABLE IF EXISTS `car_shop`;
CREATE TABLE `car_shop`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '商户ID',
  `shop_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '商户名称',
  `shop_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '门店地址',
  `user_id` bigint(0) NOT NULL COMMENT '关联用户ID（店主）',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '店主姓名',
  `capital` decimal(15, 2) NULL DEFAULT NULL COMMENT '注册资金',
  `registration_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '注册时间',
  `business_hours` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业时间',
  `license_front` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业执照正面',
  `license_back` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '营业执照反面',
  `shop_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '门店照片',
  `province` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '省份',
  `city` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '城市',
  `district` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '区/县',
  `lng` double NULL DEFAULT NULL COMMENT '经度',
  `lat` double NULL DEFAULT NULL COMMENT '纬度',
  `called` tinyint(0) NULL DEFAULT 2 COMMENT '是否支持电话叫车：1-支持，2-不支持',
  `status` tinyint(0) NULL DEFAULT 1 COMMENT '审核状态：1-待审核，2-正常，3-已拒绝，4-禁用',
  `contract` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '合同文件',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '联系方式',
  `tags` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标签',
  `service_charge_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '服务费',
  `evaluate_star` decimal(3, 2) NULL DEFAULT 5.00 COMMENT '评价星级：1星2星3星4星5星',
  `evaluate_count` int(0) NULL DEFAULT 0 COMMENT '评价总数',
  `audit_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '审核原因',
  `is_back` int(0) NULL DEFAULT 2 COMMENT '是否异地还车：1是 2否',
  `is_take` int(0) NULL DEFAULT 2 COMMENT '是否上门取送：1是 2否',
  `shop_commission` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '商家佣金比例',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '商户信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_shop
-- ----------------------------

-- ----------------------------
-- Table structure for car_shop_income_detail
-- ----------------------------
DROP TABLE IF EXISTS `car_shop_income_detail`;
CREATE TABLE `car_shop_income_detail`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `shop_id` bigint(0) NOT NULL COMMENT '商户ID',
  `title` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '收支标题',
  `amount` decimal(12, 2) NOT NULL COMMENT '金额',
  `order_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '关联订单号',
  `opt` tinyint(0) NOT NULL COMMENT '操作类型：1-增加，2-减少',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '店铺收益明细' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_shop_income_detail
-- ----------------------------

-- ----------------------------
-- Table structure for car_structure
-- ----------------------------
DROP TABLE IF EXISTS `car_structure`;
CREATE TABLE `car_structure`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `structure_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '结构名称（如两厢、三厢）',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆结构' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_structure
-- ----------------------------
INSERT INTO `car_structure` VALUES (1, '两厢', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (2, '三厢', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (3, '掀背', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (4, '旅行车', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (5, '敞篷', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (6, '硬顶', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (7, '轿跑', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (8, '双门', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (9, '四门', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (10, '单排座', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');
INSERT INTO `car_structure` VALUES (11, '双排座', '2026-02-05 03:17:58', '2026-02-05 03:17:58', 'zh-CN');

-- ----------------------------
-- Table structure for car_type
-- ----------------------------
DROP TABLE IF EXISTS `car_type`;
CREATE TABLE `car_type`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `type_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '种类名称',
  `type_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '种类图片',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `language_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '语言类型',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '车辆种类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_type
-- ----------------------------
INSERT INTO `car_type` VALUES (1, '经济型', 'https://tu.mianyazuju.com/2026/04/09/4e088740-6243-4fd8-8b2e-20c5a54d6546.jpg', '2026-02-05 03:17:15', '2026-04-09 17:23:46', 'zh-CN');
INSERT INTO `car_type` VALUES (2, '新能源', 'https://tu.mianyazuju.com/2026/06/12/f6376415-2709-4a2b-9b8a-9d24d1d73885.png', '2026-02-05 03:17:15', '2026-06-12 15:50:24', 'zh-CN');
INSERT INTO `car_type` VALUES (3, '房车', 'https://example.com/images/rv.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');
INSERT INTO `car_type` VALUES (4, 'SUV', 'https://example.com/images/suv.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');
INSERT INTO `car_type` VALUES (5, '轿车', 'https://example.com/images/sedan.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');
INSERT INTO `car_type` VALUES (6, '跑车', 'https://example.com/images/sports_car.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');
INSERT INTO `car_type` VALUES (7, '皮卡', 'https://example.com/images/pickup.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');
INSERT INTO `car_type` VALUES (8, 'MPV', 'https://example.com/images/mpv.png', '2026-02-05 03:17:15', '2026-02-05 03:17:15', 'zh-CN');

-- ----------------------------
-- Table structure for car_usage_policy
-- ----------------------------
DROP TABLE IF EXISTS `car_usage_policy`;
CREATE TABLE `car_usage_policy`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '内容',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用车规则' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_usage_policy
-- ----------------------------
INSERT INTO `car_usage_policy` VALUES (1, '退改规则', '1.让管理员修改价格', 1, '2026-03-02 14:25:46', NULL);
INSERT INTO `car_usage_policy` VALUES (2, '1.让管理员修改价格退改规则', '在订单页有补差价工具,点击申诉提交信息，审核通过即\n可补差价', 2, '2026-03-02 14:26:18', NULL);
INSERT INTO `car_usage_policy` VALUES (3, '退改规则', '如果已经付款了 就让管理员把剩下的退给你就好了', 3, '2026-03-02 14:26:50', NULL);

-- ----------------------------
-- Table structure for car_verify_sheet
-- ----------------------------
DROP TABLE IF EXISTS `car_verify_sheet`;
CREATE TABLE `car_verify_sheet`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `shop_id` bigint(0) NOT NULL COMMENT '商户ID',
  `car_info_id` bigint(0) NOT NULL COMMENT '车辆ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `mileage` int(0) NULL DEFAULT NULL COMMENT '当前里程数',
  `oil_num` int(0) NULL DEFAULT NULL COMMENT '油量或电量（百分比）',
  `predetermined_time` datetime(0) NULL DEFAULT NULL COMMENT '预定验车时间',
  `actual_time` datetime(0) NULL DEFAULT NULL COMMENT '实际验车时间',
  `car_info_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '车辆信息图片（逗号分隔）',
  `verify_img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '验车过程图片（逗号分隔）',
  `type` tinyint(0) NOT NULL COMMENT '类型：1-取车，2-还车',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `order_id` bigint(0) NULL DEFAULT NULL COMMENT '订单id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 68 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '验车单' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of car_verify_sheet
-- ----------------------------

-- ----------------------------
-- Table structure for cash_out
-- ----------------------------
DROP TABLE IF EXISTS `cash_out`;
CREATE TABLE `cash_out`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '申请提现id',
  `create_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '申请时间',
  `is_out` int(0) NULL DEFAULT NULL COMMENT '是否转账',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '提现金额',
  `out_at` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '转账时间',
  `relation_id` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '会员编号',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `zhifubao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `zhifubao_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝姓名',
  `order_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `state` int(0) NULL DEFAULT NULL COMMENT '状态 0待转账 1成功 -1退款',
  `refund` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '退款原因',
  `classify` int(0) NULL DEFAULT NULL COMMENT '提现方式 1支付宝 2微信小程序  3微信公众号',
  `wx_img` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '微信图片',
  `rate` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '利息',
  `type` int(0) NULL DEFAULT NULL COMMENT '1用户  2商户',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 172 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '提现表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cash_out
-- ----------------------------

-- ----------------------------
-- Table structure for coupon
-- ----------------------------
DROP TABLE IF EXISTS `coupon`;
CREATE TABLE `coupon`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '优惠券名称',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券描述，如：满300减50',
  `pic` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券图片',
  `type` tinyint(0) NOT NULL DEFAULT 0 COMMENT '类型：0=满减券',
  `status` tinyint(0) NOT NULL DEFAULT 1 COMMENT '状态：0=禁用，1=启用，-1=已过期',
  `amount` decimal(10, 2) NOT NULL COMMENT '面额（元）',
  `min_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '最低消费金额（满X可用）',
  `limit_count` int(0) NULL DEFAULT 0 COMMENT '发行总数量，0表示不限',
  `per_user_limit` int(0) NULL DEFAULT 1 COMMENT '每人限领张数',
  `expire_day` int(0) NULL DEFAULT NULL COMMENT '领取后有效天数',
  `issue_type` tinyint(0) NULL DEFAULT NULL COMMENT '领取方式：0=直接领取，1=注册赠送，2=积分兑换，3=活动赠送，4=邀请奖励，5=会员专享',
  `required_points` int(0) NULL DEFAULT NULL COMMENT '所需积分（仅当 issue_type=2 时有效）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '优惠券' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of coupon
-- ----------------------------
INSERT INTO `coupon` VALUES (1, '邀请好友可得优惠劵', '邀请好友可得优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/04/21/0729c768-8e0a-4b5c-b408-a4f1706ce70a.png', 0, 1, 3.00, 30.00, 1000, 2, 30, 4, 0, '2025-09-17 16:46:09', '2026-04-21 13:34:30');
INSERT INTO `coupon` VALUES (2, '新人优惠劵', '新人优惠劵新人优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/04/21/6e6e3e61-3d66-4757-b597-84a79ce60a07.jpg', 0, 1, 10.00, 100.00, 1000, 2, 3, 0, 800, '2025-09-17 16:49:35', '2026-04-21 13:31:39');
INSERT INTO `coupon` VALUES (3, '积分优惠券', '积分可以兑换的优惠券', 'https://lfd.xianmaxiong.com/upload/2026/04/21/1abe124e-50ab-4f18-8a3c-3fd82bd62aa3.png', 0, 1, 5.00, 50.00, 10000, 99999, 1, 2, 5, '2025-09-17 16:49:35', '2026-04-21 13:43:11');
INSERT INTO `coupon` VALUES (4, '会员专享优惠劵', '会员专享优惠劵', 'https://lfd.xianmaxiong.com/upload/2026/04/21/893611c0-a56a-4b14-ac65-7bd44476ca0e.jpg', 0, 1, 6.00, 100.00, 100, 1, 5, 5, NULL, '2026-04-21 13:36:30', '2026-04-21 13:36:30');

-- ----------------------------
-- Table structure for feedback
-- ----------------------------
DROP TABLE IF EXISTS `feedback`;
CREATE TABLE `feedback`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `opinion` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '意见',
  `contact` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '联系方式',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '意见反馈' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of feedback
-- ----------------------------

-- ----------------------------
-- Table structure for help_article
-- ----------------------------
DROP TABLE IF EXISTS `help_article`;
CREATE TABLE `help_article`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `category_id` bigint(0) NULL DEFAULT NULL COMMENT '分类id',
  `title` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '内容',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '帮助中心文章' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_article
-- ----------------------------
INSERT INTO `help_article` VALUES (1, 1, '如何注册', '访问首页注册', 1, '2025-09-30 14:05:48', NULL);
INSERT INTO `help_article` VALUES (2, 1, '如何登录', '访问首页登录', 2, '2025-09-30 14:06:04', NULL);
INSERT INTO `help_article` VALUES (3, 2, '如何成为会员', '掏钱', 1, '2025-09-30 14:06:24', NULL);
INSERT INTO `help_article` VALUES (4, 2, '会员有什么权益', '掏了钱再说', 1, '2025-09-30 14:06:55', NULL);

-- ----------------------------
-- Table structure for help_category
-- ----------------------------
DROP TABLE IF EXISTS `help_category`;
CREATE TABLE `help_category`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '名称',
  `client_type` int(0) NULL DEFAULT NULL COMMENT '客户端类型 1: 用户端 2:商户端',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '帮助中心分类' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of help_category
-- ----------------------------
INSERT INTO `help_category` VALUES (1, '登录问题1', 2, 1, '2025-09-30 14:05:12', '2025-10-14 16:43:53');
INSERT INTO `help_category` VALUES (2, '会员问题1', 1, 2, '2025-09-30 14:05:27', '2025-10-14 16:44:03');

-- ----------------------------
-- Table structure for illegal_type
-- ----------------------------
DROP TABLE IF EXISTS `illegal_type`;
CREATE TABLE `illegal_type`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '投诉类型id',
  `illegal` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '投诉类型',
  `forfeit_money` double(10, 2) NULL DEFAULT NULL COMMENT '该投诉罚款金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '投诉类型表（暂未使用）' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of illegal_type
-- ----------------------------

-- ----------------------------
-- Table structure for invoice
-- ----------------------------
DROP TABLE IF EXISTS `invoice`;
CREATE TABLE `invoice`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_id` bigint(0) NULL DEFAULT NULL COMMENT '订单ID',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '内容',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型 1个人 2公司',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1待开票 2已开票',
  `credit_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '纳税人识别号',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '地址',
  `phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `open_bank` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '开户行',
  `bank_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '银行账号',
  `receive_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '接收邮箱',
  `receive_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '接收手机号',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '发票' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invoice
-- ----------------------------

-- ----------------------------
-- Table structure for invoice_info
-- ----------------------------
DROP TABLE IF EXISTS `invoice_info`;
CREATE TABLE `invoice_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型 1个人 2公司',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1待开票 2已开票',
  `credit_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '纳税人识别号',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '地址',
  `phone` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `open_bank` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '开户行',
  `bank_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '银行账号',
  `receive_email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '接收邮箱',
  `receive_phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '接收手机号',
  `is_default` tinyint(1) NULL DEFAULT NULL COMMENT '是否默认 1=否 2=是',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '发票信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of invoice_info
-- ----------------------------

-- ----------------------------
-- Table structure for messages
-- ----------------------------
DROP TABLE IF EXISTS `messages`;
CREATE TABLE `messages`  (
  `id` bigint(0) UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '消息ID',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '消息内容',
  `image_urls` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图片URL，逗号分隔',
  `url` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '跳转链接',
  `type` tinyint(0) NOT NULL COMMENT '消息类型: 1=系统消息, 2=用户消息',
  `user_id` bigint(0) UNSIGNED NOT NULL COMMENT '接收用户ID',
  `data_id` bigint(0) UNSIGNED NULL DEFAULT NULL COMMENT '关联数据ID（如服务ID、订单ID等）',
  `is_read` tinyint(1) NULL DEFAULT 0 COMMENT '是否已读: 0=未读, 1=已读',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `audit_status` int(0) NULL DEFAULT NULL COMMENT '审核状态: 0=待审核, 1=审核通过, 2=审核拒绝',
  `audit_remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '审核原因',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id_is_read`(`user_id`, `is_read`) USING BTREE COMMENT '用户消息状态查询索引',
  INDEX `idx_type_create_time`(`type`, `create_time`) USING BTREE COMMENT '按类型和时间查询索引',
  INDEX `idx_user_id_create_time`(`user_id`, `create_time`) USING BTREE COMMENT '用户消息时间线索引'
) ENGINE = InnoDB AUTO_INCREMENT = 304 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '消息信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of messages
-- ----------------------------

-- ----------------------------
-- Table structure for modify_lease
-- ----------------------------
DROP TABLE IF EXISTS `modify_lease`;
CREATE TABLE `modify_lease`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '修改的租期id',
  `order_id` bigint(0) NULL DEFAULT NULL COMMENT '订单id',
  `lease_take_time` datetime(0) NULL DEFAULT NULL COMMENT '修改的取车时间',
  `lease_back_time` datetime(0) NULL DEFAULT NULL COMMENT '修改的还车时间',
  `lease_days` int(0) NULL DEFAULT NULL COMMENT '修改的租借天数',
  `lease_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '修改的租赁费用',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '总原价',
  `actual_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '实际支付费用',
  `lease_pay_type` int(0) NULL DEFAULT NULL COMMENT '支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额',
  `lease_is_pay` int(0) NULL DEFAULT 2 COMMENT '是否支付：1是 2否',
  `lease_pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付时间',
  `lease_order_sn` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付订单号',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '修改租期相关' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of modify_lease
-- ----------------------------

-- ----------------------------
-- Table structure for msg
-- ----------------------------
DROP TABLE IF EXISTS `msg`;
CREATE TABLE `msg`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `code` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '短信验证码',
  `phone` varchar(255) CHARACTER SET big5 COLLATE big5_chinese_ci NULL DEFAULT NULL COMMENT '电话',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `index_name`(`code`, `phone`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 127 CHARACTER SET = big5 COLLATE = big5_chinese_ci COMMENT = '验证码表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of msg
-- ----------------------------

-- ----------------------------
-- Table structure for notification_template
-- ----------------------------
DROP TABLE IF EXISTS `notification_template`;
CREATE TABLE `notification_template`  (
  `id` bigint(0) NOT NULL COMMENT 'id',
  `temp_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '模板编号',
  `bus_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '业务类型',
  `name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '模板名称',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '模板标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '模板内容',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `tri_temp_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '三方模板编号',
  `tri_temp_param` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '三方模板参数',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '通知消息模板' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of notification_template
-- ----------------------------

-- ----------------------------
-- Table structure for pay_details
-- ----------------------------
DROP TABLE IF EXISTS `pay_details`;
CREATE TABLE `pay_details`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '支付明细id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '1微信 1app微信 2微信公众号 3微信小程序 4支付宝app支付  5支付宝H5支付 6余额',
  `trade_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '交易类型 H5 APP MWEB QRCODE',
  `order_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '订单编号',
  `trade_no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '第三方平台支付流水号',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `business_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '业务类型',
  `state` int(0) NULL DEFAULT NULL COMMENT '0待支付 1支付成功 2失败 3退款',
  `pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `extend` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '扩展字段（店铺id等）',
  `relation_id` bigint(0) NULL DEFAULT NULL COMMENT '关联id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1251 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '支付表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of pay_details
-- ----------------------------

-- ----------------------------
-- Table structure for point_records
-- ----------------------------
DROP TABLE IF EXISTS `point_records`;
CREATE TABLE `point_records`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '积分变化明细id',
  `points_amount` int(0) NULL DEFAULT NULL COMMENT '积分数量',
  `points_type` int(0) NULL DEFAULT NULL COMMENT '1增2减',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `point_description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '积分描述',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 38 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '积分记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of point_records
-- ----------------------------

-- ----------------------------
-- Table structure for renew_info
-- ----------------------------
DROP TABLE IF EXISTS `renew_info`;
CREATE TABLE `renew_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '续租id',
  `take_time` datetime(0) NULL DEFAULT NULL COMMENT '取车时间',
  `back_time` datetime(0) NULL DEFAULT NULL COMMENT '还车时间',
  `renew_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '续租需缴纳金额',
  `order_id` bigint(0) NULL DEFAULT NULL COMMENT '订单id',
  `order_number` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付的订单号',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `is_pay` int(0) NULL DEFAULT 2 COMMENT '是否支付：1已支付 2未支付',
  `pay_type` int(0) NULL DEFAULT NULL COMMENT '支付方式 1微信app 2微信H5 3微信小程序 4支付宝app 5支付宝H5 6paypal 7stripe-H5 8stripe-App 9余额',
  `pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付时间',
  `renew_days` int(0) NULL DEFAULT NULL COMMENT '续租天数',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '续租信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of renew_info
-- ----------------------------

-- ----------------------------
-- Table structure for sms_template
-- ----------------------------
DROP TABLE IF EXISTS `sms_template`;
CREATE TABLE `sms_template`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `biz_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '业务标识 例如: login register',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '模板内容',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '短信模板' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sms_template
-- ----------------------------
INSERT INTO `sms_template` VALUES (1, 'login', '【%s】验证码：%s,此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息。', '2025-07-09 13:12:39', '2026-02-03 05:36:59');
INSERT INTO `sms_template` VALUES (2, 'register', '【%s】验证码：%s,此验证码可用于登录或注册，10分钟内有效，如非您本人操作，可忽略本条消息。', '2025-07-09 13:13:21', '2026-02-03 05:36:54');
INSERT INTO `sms_template` VALUES (3, 'common', '【%s】您的验证码是%s。如非本人操作，请忽略本短信', '2025-07-09 13:14:02', '2026-02-03 05:36:49');

-- ----------------------------
-- Table structure for sys_captcha
-- ----------------------------
DROP TABLE IF EXISTS `sys_captcha`;
CREATE TABLE `sys_captcha`  (
  `uuid` char(36) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT 'uuid',
  `code` varchar(6) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '验证码',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`uuid`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_captcha
-- ----------------------------

-- ----------------------------
-- Table structure for sys_complaint
-- ----------------------------
DROP TABLE IF EXISTS `sys_complaint`;
CREATE TABLE `sys_complaint`  (
  `complaint_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '投诉id',
  `order_type` int(0) NULL DEFAULT NULL COMMENT '订单类型 0回收订单 1普通商品订单 2商品投诉 3聊天投诉',
  `order_number` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '订单号',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '投诉人id',
  `defendant_user_id` int(0) NULL DEFAULT NULL COMMENT '被投诉人id',
  `illegal_id` int(0) NULL DEFAULT NULL COMMENT '投诉类型id',
  `deduct_money` double(10, 2) NULL DEFAULT NULL COMMENT '扣款金额',
  `wrong_explain` text CHARACTER SET utf8mb4 COLLATE utf8mb4_croatian_ci NULL COMMENT '违规说明',
  `complaint_time` datetime(0) NULL DEFAULT NULL COMMENT '投诉时间',
  `complaint_state` int(0) NULL DEFAULT NULL COMMENT '本投诉状态（1可申诉；2申诉中；3申诉未通过；4申诉通过；5用户发起投诉；6用户投诉被拒绝）',
  `audit_message` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '管理员审核理由',
  `appeal_message` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_croatian_ci NULL DEFAULT NULL COMMENT '申诉理由',
  `appeal_time` datetime(0) NULL DEFAULT NULL COMMENT '申诉时间',
  `city_id` int(0) NULL DEFAULT NULL COMMENT '城市id',
  `complaint_img` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '投诉的图片',
  PRIMARY KEY (`complaint_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 174 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '投诉表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_complaint
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `param_key` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'key',
  `param_value` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'value',
  `status` tinyint(0) NULL DEFAULT 1 COMMENT '状态   0：隐藏   1：显示',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `param_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型',
  `param_type_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '类型描述',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `param_key`(`param_key`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 140 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统配置信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, 'file_storage_type', '', 1, '上传文件存储平台 local:本地 s3:s3云存储 ali: 阿里OSS s3:兼容s3协议的服务', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (2, 'file_local_upload_path', '', 1, '本地上传路径', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (3, 'sms_platform', '', 1, '短信平台 1:腾讯云 2: 阿里云 3: 短信宝', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (4, 'sms_smsbao_username', '', 1, '短信宝用户名', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (5, 'sms_smsbao_password', '', 1, '短信宝密码', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (6, 'sms_ali_access_key', '', 1, '阿里云短信accessKeyId', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (7, 'sms_ali_access_secret', '', 1, '阿里云短信accessSecret', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (8, 'sys_server_name', '', 1, '后台服务名称', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (9, 'sms_tencent_client_id', '', 1, '腾讯云短信clientId', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (10, 'sms_tencent_client_secret', '', 1, '腾讯云短信clientSecret', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (11, 'sys_h5_domain', '', 1, 'h5服务域名配置', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (12, 'sys_admin_domain', '', 1, '后台管理平台域名配置', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (13, 'pay_paypal_callback_success_uri', '', 1, 'paypal支付成功回调地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (14, 'pay_paypal_callback_cancel_uri', '', 1, 'paypal支付失败回调地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (15, 'pay_paypal_client_id', '', 1, 'paypal支付clientId', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (16, 'pay_paypal_client_secret', '', 1, 'paypal支付clientSecret', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (17, 'pay_paypal_mode', '', 1, 'paypal支付环境（live表示生产，sandbox表示沙盒）', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (18, 'pay_ali_appid', '', 1, '支付宝appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (19, 'pay_ali_public_key', '', 1, '支付宝公钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (20, 'pay_ali_private_key', '', 1, '支付宝商户秘钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (21, 'pay_paypal_success_uri', '', 1, 'paypal支付成功跳转地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (22, 'pay_paypal_failed_uri', '', 1, 'paypal支付失败跳转地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (23, 'pay_stripe_api_key', '', 1, 'stripe回调验证签名', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (24, 'pay_stripe_public_key', '', 1, 'stripe支付公钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (25, 'pay_stripe_private_key', '', 1, 'stripe支付秘钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (26, 'pay_stripe_callback_success_uri', '', 1, 'stripe支付成功跳转地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (27, 'pay_stripe_callback_failed_uri', '', 1, 'stripe支付失败跳转地址', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (28, 'sys_wechat_app_appid', '', 1, '微信APPappId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (29, 'pay_wechat_mch_key', '', 1, '微信商户key', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (30, 'pay_wechat_mch_id', '', 1, '微信商户号mchId', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (31, 'sys_wechat_h5_appid', '', 1, '微信公众号appId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (32, 'sys_wechat_jsapi_appid', '', 1, '微信小程序appId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (33, 'mail_host', '', 1, '邮箱服务器地址', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (34, 'mail_send_mail', '', 1, '发送信息邮箱', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (35, 'mail_port', '', 1, '邮箱端口号', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (36, 'mail_auth_code', '', 1, '邮箱授权码', 'mail', '邮件配置');
INSERT INTO `sys_config` VALUES (37, 'translate_baidu_api_key', '', 1, '百度云翻译apiKey', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (38, 'translate_baidu_secret_key', '', 1, '百度云翻译secretKey', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (39, 'file_bt_endpoint', '', 1, '宝塔上传地址', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (41, 'sys_domain', '', 1, '域名', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (43, 'pay_wx_mch_key', '', 1, '微信支付商户秘钥', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (44, 'pay_wx_mch_id', '', 1, '微信支付商户号', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (45, 'pay_wx_app_id', '', 1, '微信支付app appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (46, 'pay_wx_h5_app_id', '', 1, '微信支付h5 appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (47, 'pay_wx_jsapi_app_id', '', 1, '微信支付jsapi appid', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (50, 'file_endpoint', '', 1, '第三方文件存储endpoint', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (51, 'file_bucket', '', 1, '第三方文件存储bucket', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (52, 'file_ali_oss_accessKeyId', '', 1, '阿里oss accessKeyId', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (53, 'file_ali_oss_secretAccessKey', '', 1, '阿里oss secretAccessKey', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (54, 'pay_ali_app_cert_path', '', 1, '支付宝应用公钥证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (59, 'pay_ali_alipay_public_cert_path', '', 1, '支付宝公钥证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (60, 'pay_ali_root_cert_path', '', 1, '支付宝根证书路径', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (61, 'pay_ali_mode', '', 1, '支付宝支付方式 1秘钥 2证书', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (62, 'pay_ali_sandbox', '', 1, '支付宝是否开启沙箱模式 1: 是 2: 否', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (63, 'map_platform', '', 1, '地图平台 tencent: 腾讯地图 tianditu：天地图 google：谷歌地图 amap: 高德地图', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (64, 'map_google_key', '', 1, '谷歌地图key', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (65, 'map_tianditu_key', '', 1, '天地图key', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (66, 'map_tencent_key', '', 1, '腾讯地图key', 'map', '地图配置');
INSERT INTO `sys_config` VALUES (67, 'sys_getui_appid', '', 1, '个推通知appid', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (68, 'sys_getui_appkey', '', 1, '个推通知appkey', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (69, 'sys_getui_mastersecret', '', 1, '个推通知mastersecret', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (70, 's3_endpoint', '', 1, 's3 endpoint', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (71, 's3_access_key', '', 1, 's3 access key', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (72, 's3_secret_key', '', 1, 's3 secret key', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (73, 's3_region', '', 1, 's3 region', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (74, 's3_bucket', '', 1, 's3 bucket', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (75, 'file_cdn_domain', '', 1, '第三方文件存储cdn域名', 'file', '文件配置');
INSERT INTO `sys_config` VALUES (76, 'pay_wx_key_path', '', 1, '微信支付p12证书', 'pay', '支付配置');
INSERT INTO `sys_config` VALUES (77, 'sys_about_me', '', 1, '关于我们', 'prot', '协议配置');
INSERT INTO `sys_config` VALUES (78, 'prot_user', '', 1, '用户协议', 'prot', '协议配置');
INSERT INTO `sys_config` VALUES (79, 'prot_privacy', '', 1, '隐私政策', 'prot', '协议配置');
INSERT INTO `sys_config` VALUES (80, 'prot_user_cancel', '', 1, '用户注销', 'prot', '协议配置');
INSERT INTO `sys_config` VALUES (81, 'sys_invite_poster', '', 1, '邀请海报 ', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (82, 'sys_invite_text', '', 1, '邀请语', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (83, 'sys_wx_customer', '', 1, '企业微信客服链接', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (84, 'sys_wx_customer_appid', '', 1, '企业微信客服appid', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (85, 'sys_customer_type', '', 1, '客服类型 1手机号 2企业微信 3客服二维码 ', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (86, 'sys_customer_phone', '', 1, '客服电话', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (87, 'sys_customer_qrcode', '', 1, '客服二维码', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (88, 'sys_customer_wx_number', '', 1, '客服微信号', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (89, 'biz_rental_contract', '', 1, '汽车租赁合同', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (90, 'biz_rental_cancel', '', 1, '租车取消规则', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (91, 'biz_rental_fuel', '', 1, '租车油费及加油服务费', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (92, 'biz_rental_area', '', 1, '用车区域', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (93, 'biz_rental_deposit', '', 1, '押金金额', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (94, 'biz_service_charge_price_desc', '', 1, '基础服务费描述', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (95, 'penalty_for_overdue_deduction', '', 0, '超时取车扣除违约金（百分比）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (96, 'mini_program_is_online', '', 1, '小程序是否已上线', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (97, 'wx_app_secret', '', 1, '小程序秘钥', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (98, 'app_push_app_key', '', 1, 'APP消息推送PushAppKey', 'push', '消息推送配置');
INSERT INTO `sys_config` VALUES (99, 'app_push_app_id', '', 1, 'APP消息推送PushAppId', 'push', '消息推送配置');
INSERT INTO `sys_config` VALUES (100, 'app_push_master_secret', '', 1, 'APP消息推送PushMasterSecret', 'push', '消息推送配置');
INSERT INTO `sys_config` VALUES (101, 'sms_ali_template_login', '', 1, '阿里云登陆或注册模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (102, 'sms_ali_template_forget', '', 1, '阿里云找回密码模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (103, 'sms_ali_template_bind', '', 1, '阿里云绑定手机号模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (104, 'sms_ali_template_wd', '', 1, '阿里云未读消息模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (105, 'sms_ali_template_order', '', 1, '阿里云下单通知模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (106, 'sms_ali_template_cancel', '', 1, '阿里云取消订单通知模板code（开启阿里云短信必须配置）', 'sms', '短信配置');
INSERT INTO `sys_config` VALUES (107, 'baidu_api_key', '', 1, '百度云审核apiKey', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (108, 'baidu_secret_key', '', 1, '百度云审核secretKey', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (109, 'baidu_examine', '', 1, '是否开启百度云审核：1是  2否', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (110, 'points_per_completed_order', '', 1, '完成每单给用户多少积分', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (111, 'overdue_return_deduction', '', 1, '超时还车扣除违约金（百分比）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (112, 'wx_send_msg_tz', '', 1, '微信消息通知', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (113, 'shop_rate', '', 1, '平台抽取商家的佣金比例（0就是不分）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (114, 'minimum_withdrawal', '', 1, '提现最低额度', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (115, 'maximum_withdrawal', '', 1, '最高提现金额', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (116, 'wx_withdrawal_method', '', 1, '微信提现方式 1自动 2手动', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (117, 'withdrawal_fee', '', 1, '提现手续费（用户提现时候的手续费，可以作为平台服务费使用，设置0.3就是百分之30，举例提现100服务费30，到账70）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (118, 'alipay_transfer', '', 1, '支付宝转账方式 1支付宝证书  2支付宝秘钥 3手动', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (119, 'alipay_payout', '', 1, '支付宝转账场景', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (120, 'wechat_pay_cert_path', '', 1, '微信转账证书路径（pem格式）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (121, 'merchant_serial_no', '', 1, '商户证书序列号', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (122, 'api_v3_key', '', 1, '商户APIV3密钥', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (123, 'invoice_instructions', '', 1, '发票说明', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (124, 'sys_wechat_jsapi_secret', '', 1, '微信小程序秘钥', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (125, 'sys_wechat_h5_secret', '', 1, '微信公众号秘钥', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (126, 'sh_wechat_jsapi_appid', '', 1, '商户端微信小程序appId', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (127, 'sh_wechat_jsapi_secret', '', 1, '商户端微信小程序秘钥', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (128, 'sys_wx_withdraw', '', 1, '是否开启微信提现', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (129, 'sys_ali_withdraw', '', 1, '是否开启支付宝提现', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (130, 'client_download_link', '', 1, '用户端下载apk链接', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (131, 'shop_download_link', '', 1, '商户端下载apk链接', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (132, 'app_h5_promotion_copy', '', 1, 'APP h5 推广文案', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (133, 'wx_promotion_copy', '', 1, '微信小程序推广文案', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (134, 'sys_invite_code', '', 1, '官方邀请码', 'sys', '系统配置');
INSERT INTO `sys_config` VALUES (135, 'cancel_order_time', '', 1, '订单未支付多久取消订单（分钟）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (136, 'upload_information', '', 1, '最晚多长时间可上传违章信息（天）', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (137, 'one_commission', '', 1, '一级佣金默认分成比例', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (138, 'two_commission', '', 1, '二级佣金默认分成比例', 'biz', '业务配置');
INSERT INTO `sys_config` VALUES (139, 'sys_wechat_mp_login_open', '', 1, '是否开启微信公众号登录（H5微信内置浏览器）', 'wechat', '微信配置');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典名称',
  `type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典类型',
  `code` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典码',
  `value` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '字典值',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '排序',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `del_flag` int(0) NULL DEFAULT 0 COMMENT '删除标记  -1：已删除  0：正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `type`(`type`, `code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '数据字典表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------

-- ----------------------------
-- Table structure for sys_evaluate
-- ----------------------------
DROP TABLE IF EXISTS `sys_evaluate`;
CREATE TABLE `sys_evaluate`  (
  `evaluate_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '用户id(评分人)',
  `shop_id` bigint(0) NULL DEFAULT NULL COMMENT '商家id',
  `evaluate_message` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL COMMENT '评价内容',
  `satisfaction_flag` int(0) NULL DEFAULT NULL COMMENT '评级 1:1星 2:2星 3:3星 4:4星 5:5星',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '评价时间',
  `evaluate_img` text CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL COMMENT '评价图片',
  `is_delete` int(0) NULL DEFAULT 0 COMMENT '是否已删除0否 -1是',
  `recycle_status` int(0) NULL DEFAULT NULL COMMENT '是否回收订单 0否 1是',
  `feedback_status` int(0) NULL DEFAULT NULL COMMENT '评价审核: 0待审核 1已通过 2未通过',
  `feedback_content` varchar(255) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL COMMENT '评价内容',
  `order_id` bigint(0) NULL DEFAULT NULL COMMENT '订单id',
  PRIMARY KEY (`evaluate_id`) USING BTREE,
  INDEX `idx_evaluate_userid_feedbackstatus`(`user_id`, `feedback_status`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3354 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci COMMENT = '评价表 用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_evaluate
-- ----------------------------

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  `operation` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户操作',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '请求方法',
  `params` varchar(5000) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '请求参数',
  `time` bigint(0) NOT NULL COMMENT '执行时长(毫秒)',
  `ip` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'IP地址',
  `create_date` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 119 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统日志' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_log
-- ----------------------------
INSERT INTO `sys_log` VALUES (1, 'admin', '代理商客户项目列表', 'com.sqx.ops.remote.agent.customer.project.controller.AgentCustomerProjectController.page()', '[{\"agentId\":5,\"customerInfoId\":1,\"customerInfoName\":\"\",\"projectInfoId\":1,\"projectInfoName\":\"\",\"projectVersion\":\"\",\"imageId\":1,\"imageName\":\"\",\"page\":1,\"limit\":1}]', 911, '127.0.0.1', '2024-10-30 16:57:59');
INSERT INTO `sys_log` VALUES (2, 'admin', '刷新缓存', 'com.sqx.system.controller.SysConfigController.refresh()', '[]', 38, '127.0.0.1', '2025-04-21 16:28:43');
INSERT INTO `sys_log` VALUES (3, 'admin', '刷新缓存', 'com.sqx.system.controller.SysConfigController.refresh()', '[]', 17, '127.0.0.1', '2025-04-21 16:29:29');
INSERT INTO `sys_log` VALUES (4, 'admin', '刷新缓存', 'com.sqx.system.controller.SysConfigController.refresh()', '[]', 13, '127.0.0.1', '2025-04-21 16:29:42');
INSERT INTO `sys_log` VALUES (5, 'admin', '刷新缓存', 'com.sqx.system.controller.SysConfigController.refresh()', '[]', 13, '127.0.0.1', '2025-04-21 16:30:27');
INSERT INTO `sys_log` VALUES (6, 'admin', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":2,\"parentId\":1,\"name\":\"管理员列表\",\"url\":\"user\",\"type\":1,\"icon\":\"admin\",\"orderNum\":1}]', 9, '192.168.0.136', '2025-08-15 11:26:50');
INSERT INTO `sys_log` VALUES (7, 'admin', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":3,\"parentId\":1,\"name\":\"角色管理\",\"url\":\"role\",\"type\":1,\"icon\":\"role\",\"orderNum\":2}]', 12, '192.168.0.136', '2025-08-15 11:26:58');
INSERT INTO `sys_log` VALUES (8, 'admin', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":4,\"parentId\":1,\"name\":\"菜单管理\",\"url\":\"menu\",\"type\":1,\"icon\":\"menu\",\"orderNum\":3}]', 12, '192.168.0.136', '2025-08-15 11:27:05');
INSERT INTO `sys_log` VALUES (9, 'admin', '保存用户', 'com.sqx.system.controller.SysUserController.save()', '[{\"userId\":13,\"username\":\"nyy\",\"password\":\"86cf35b8bf72395a51b236f5d902d19deac8213d591c94eedc1a05514111e2c8\",\"salt\":\"frtMiYuvh1kf4fHpIWld\",\"email\":\"123@qq.com\",\"mobile\":\"15200000000\",\"status\":1,\"roleIdList\":[1],\"createUserId\":1,\"createTime\":\"Aug 15, 2025 11:39:59 AM\"}]', 336, '192.168.0.136', '2025-08-15 11:40:00');
INSERT INTO `sys_log` VALUES (10, 'admin', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":1,\"menuIdList\":[40,39,82,83,2,15,16,17,18,3,19,20,21,22,4,23,24,25,26,null,1]}]', 27, '192.168.0.136', '2025-08-15 13:13:30');
INSERT INTO `sys_log` VALUES (11, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[32]', 1, '192.168.0.136', '2025-08-15 13:27:37');
INSERT INTO `sys_log` VALUES (12, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[39,82,83,1,261,262,263,264,265,2,15,16,17,18,3,19,20,21,22,4,23,24,25,26,null]}]', 14, '192.168.0.136', '2025-08-15 13:42:08');
INSERT INTO `sys_log` VALUES (13, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[39,82,83,2,15,16,17,18,3,19,20,21,22,4,23,24,25,26,null,1]}]', 13, '192.168.0.136', '2025-08-15 13:42:50');
INSERT INTO `sys_log` VALUES (14, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":2,\"parentId\":0,\"name\":\"管理员列表\",\"url\":\"user\",\"type\":1,\"icon\":\"svg:zhanghao.svg\",\"orderNum\":21}]', 6, '192.168.0.136', '2025-08-15 13:44:51');
INSERT INTO `sys_log` VALUES (15, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":3,\"parentId\":0,\"name\":\"角色管理\",\"url\":\"role\",\"type\":1,\"icon\":\"svg:tag.svg\",\"orderNum\":22}]', 10, '192.168.0.136', '2025-08-15 13:45:12');
INSERT INTO `sys_log` VALUES (16, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":4,\"parentId\":0,\"name\":\"菜单管理\",\"url\":\"menu\",\"type\":1,\"icon\":\"svg:all.svg\",\"orderNum\":23}]', 12, '192.168.0.136', '2025-08-15 13:45:27');
INSERT INTO `sys_log` VALUES (17, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":39,\"parentId\":0,\"name\":\"系统配置\",\"url\":\"allocationList\",\"perms\":\"\",\"type\":1,\"icon\":\"svg:cog-fill.svg\",\"orderNum\":19}]', 5, '192.168.0.136', '2025-08-15 13:45:53');
INSERT INTO `sys_log` VALUES (18, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[265]', 20, '192.168.0.136', '2025-08-15 13:45:59');
INSERT INTO `sys_log` VALUES (19, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[264]', 13, '192.168.0.136', '2025-08-15 13:46:02');
INSERT INTO `sys_log` VALUES (20, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[263]', 12, '192.168.0.136', '2025-08-15 13:46:04');
INSERT INTO `sys_log` VALUES (21, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[262]', 7, '192.168.0.136', '2025-08-15 13:46:07');
INSERT INTO `sys_log` VALUES (22, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[261]', 4, '192.168.0.136', '2025-08-15 13:46:09');
INSERT INTO `sys_log` VALUES (23, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[1]', 0, '192.168.0.136', '2025-08-15 13:46:12');
INSERT INTO `sys_log` VALUES (24, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[1]', 0, '192.168.0.136', '2025-08-15 14:03:57');
INSERT INTO `sys_log` VALUES (25, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[1]', 0, '192.168.0.136', '2025-08-15 14:05:10');
INSERT INTO `sys_log` VALUES (26, 'nyy', '删除菜单', 'com.sqx.system.controller.SysMenuController.delete()', '[1]', 0, '192.168.0.136', '2025-08-15 14:27:33');
INSERT INTO `sys_log` VALUES (27, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":39,\"parentId\":0,\"name\":\"系统配置\",\"url\":\"allocationList\",\"perms\":\"\",\"type\":1,\"icon\":\"svg:cog-fill.svg\",\"orderNum\":1}]', 6, '192.168.0.136', '2025-08-19 10:18:58');
INSERT INTO `sys_log` VALUES (28, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":350,\"parentId\":0,\"name\":\"用户中心\",\"url\":\"userList\",\"type\":1,\"icon\":\"svg:user-group-fill.svg\",\"orderNum\":2}]', 14, '192.168.0.136', '2025-08-19 10:19:34');
INSERT INTO `sys_log` VALUES (29, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":351,\"parentId\":350,\"name\":\"查看\",\"perms\":\"userList:list\",\"type\":2}]', 12, '192.168.0.136', '2025-08-19 10:19:53');
INSERT INTO `sys_log` VALUES (30, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":352,\"parentId\":350,\"name\":\"修改\",\"perms\":\"userList:update\",\"type\":2}]', 7, '192.168.0.136', '2025-08-19 10:20:10');
INSERT INTO `sys_log` VALUES (31, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":353,\"parentId\":350,\"name\":\"删除\",\"perms\":\"userList:delete\",\"type\":2}]', 11, '192.168.0.136', '2025-08-19 10:20:25');
INSERT INTO `sys_log` VALUES (32, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":354,\"parentId\":0,\"name\":\"首页装修\",\"url\":\"bannerList\",\"type\":1,\"icon\":\"svg:all.svg\",\"orderNum\":3}]', 12, '192.168.0.136', '2025-08-19 10:21:00');
INSERT INTO `sys_log` VALUES (33, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":355,\"parentId\":354,\"name\":\"查看\",\"perms\":\"bannerList:list\",\"type\":2}]', 12, '192.168.0.136', '2025-08-19 10:21:13');
INSERT INTO `sys_log` VALUES (34, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":356,\"parentId\":354,\"name\":\"添加\",\"perms\":\"bannerList:add\",\"type\":2}]', 12, '192.168.0.136', '2025-08-19 10:21:27');
INSERT INTO `sys_log` VALUES (35, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":357,\"parentId\":354,\"name\":\"修改\",\"perms\":\"bannerList:update\",\"type\":2}]', 13, '192.168.0.136', '2025-08-19 10:21:50');
INSERT INTO `sys_log` VALUES (36, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":358,\"parentId\":354,\"name\":\"删除\",\"perms\":\"bannerList:delete\",\"type\":2}]', 15, '192.168.0.136', '2025-08-19 10:22:08');
INSERT INTO `sys_log` VALUES (37, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":359,\"parentId\":0,\"name\":\"消息中心\",\"url\":\"message\",\"type\":1,\"icon\":\"svg:commentlines-fill.svg\",\"orderNum\":4}]', 5, '192.168.0.136', '2025-08-19 10:22:52');
INSERT INTO `sys_log` VALUES (38, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":360,\"parentId\":359,\"name\":\"查看\",\"perms\":\"message:list\",\"type\":2}]', 13, '192.168.0.136', '2025-08-19 10:23:05');
INSERT INTO `sys_log` VALUES (39, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":361,\"parentId\":0,\"name\":\"会员配置\",\"url\":\"IntegralGoods\",\"type\":1,\"icon\":\"svg:database-plus.svg\",\"orderNum\":5}]', 12, '192.168.0.136', '2025-08-19 10:23:35');
INSERT INTO `sys_log` VALUES (40, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":362,\"parentId\":361,\"name\":\"查看\",\"perms\":\"IntegralGoods:list\",\"type\":2}]', 12, '192.168.0.136', '2025-08-19 10:23:48');
INSERT INTO `sys_log` VALUES (41, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":363,\"parentId\":361,\"name\":\"添加\",\"perms\":\"IntegralGoods:add\",\"type\":2}]', 5, '192.168.0.136', '2025-08-19 10:24:02');
INSERT INTO `sys_log` VALUES (42, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":364,\"parentId\":361,\"name\":\"修改\",\"perms\":\"IntegralGoods:update\",\"type\":2}]', 4, '192.168.0.136', '2025-08-19 10:24:18');
INSERT INTO `sys_log` VALUES (43, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":365,\"parentId\":361,\"name\":\"删除\",\"perms\":\"IntegralGoods:delete\",\"type\":2}]', 12, '192.168.0.136', '2025-08-19 10:24:43');
INSERT INTO `sys_log` VALUES (44, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[39,82,83,350,353,352,351,354,355,356,357,358,359,360,361,365,362,363,364,2,15,16,17,18,3,19,20,21,22,4,23,24,25,26,null]}]', 243, '192.168.0.136', '2025-08-19 10:24:55');
INSERT INTO `sys_log` VALUES (45, 'liuduo', '删除用户', 'com.sqx.system.controller.SysUserController.delete()', '[[14]]', 8, '192.168.0.117', '2026-04-01 16:22:41');
INSERT INTO `sys_log` VALUES (46, 'liuduo', '修改用户', 'com.sqx.system.controller.SysUserController.update()', '[{\"userId\":14,\"username\":\"liuduo\",\"password\":\"bbc95f86201288f0228020073c0cfbc4a1540d19c54a5deac46abf8662f6e4ca\",\"salt\":\"xM7pzEn3GjZf9sn2rhHV\",\"email\":\"123@qq.com\",\"mobile\":\"15929628330\",\"status\":1,\"roleIdList\":[1],\"createUserId\":14}]', 153, '192.168.0.117', '2026-04-01 16:23:00');
INSERT INTO `sys_log` VALUES (47, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":4,\"parentId\":0,\"parentName\":\"\",\"name\":\"菜单管理\",\"url\":\"menu\",\"type\":1,\"icon\":\"Tools\",\"orderNum\":23}]', 14, '192.168.0.136', '2026-04-01 16:42:23');
INSERT INTO `sys_log` VALUES (48, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":3,\"parentId\":0,\"parentName\":\"\",\"name\":\"角色管理\",\"url\":\"role\",\"type\":1,\"icon\":\"User\",\"orderNum\":22}]', 8, '192.168.0.136', '2026-04-01 16:42:39');
INSERT INTO `sys_log` VALUES (49, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":2,\"parentId\":0,\"parentName\":\"\",\"name\":\"管理员列表\",\"url\":\"user\",\"type\":1,\"icon\":\"UserFilled\",\"orderNum\":21}]', 5, '192.168.0.136', '2026-04-01 16:42:52');
INSERT INTO `sys_log` VALUES (50, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":39,\"parentId\":0,\"parentName\":\"\",\"name\":\"系统配置\",\"url\":\"allocationList\",\"perms\":\"\",\"type\":1,\"icon\":\"Setting\",\"orderNum\":20}]', 7, '192.168.0.136', '2026-04-01 16:45:16');
INSERT INTO `sys_log` VALUES (51, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":366,\"parentId\":0,\"parentName\":\"\",\"name\":\"数据中心\",\"url\":\"home\",\"perms\":\"\",\"type\":1,\"icon\":\"Calendar\",\"orderNum\":1}]', 10, '192.168.0.136', '2026-04-01 16:47:44');
INSERT INTO `sys_log` VALUES (52, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":367,\"parentId\":366,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"home:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 10, '192.168.0.136', '2026-04-01 16:48:01');
INSERT INTO `sys_log` VALUES (53, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":350,\"parentId\":0,\"parentName\":\"\",\"name\":\"用户中心\",\"url\":\"userList\",\"type\":1,\"icon\":\"Avatar\",\"orderNum\":2}]', 8, '192.168.0.136', '2026-04-01 16:48:19');
INSERT INTO `sys_log` VALUES (54, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":368,\"parentId\":0,\"parentName\":\"\",\"name\":\"财务中心\",\"url\":\"financeList\",\"perms\":\"\",\"type\":1,\"icon\":\"Money\",\"orderNum\":3}]', 8, '192.168.0.136', '2026-04-01 16:50:14');
INSERT INTO `sys_log` VALUES (55, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":369,\"parentId\":368,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"financeList:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 16:50:31');
INSERT INTO `sys_log` VALUES (56, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":370,\"parentId\":368,\"parentName\":\"\",\"name\":\"审核\",\"url\":\"\",\"perms\":\"financeList:shehe\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 16:50:52');
INSERT INTO `sys_log` VALUES (57, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":354,\"parentId\":0,\"parentName\":\"\",\"name\":\"首页装修\",\"url\":\"bannerList\",\"type\":1,\"icon\":\"Help\",\"orderNum\":6}]', 7, '192.168.0.136', '2026-04-01 16:51:15');
INSERT INTO `sys_log` VALUES (58, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":359,\"parentId\":0,\"parentName\":\"\",\"name\":\"消息中心\",\"url\":\"message\",\"type\":1,\"icon\":\"ChatDotSquare\",\"orderNum\":7}]', 7, '192.168.0.136', '2026-04-01 16:51:59');
INSERT INTO `sys_log` VALUES (59, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":371,\"parentId\":0,\"parentName\":\"\",\"name\":\"注销中心\",\"url\":\"messageZx\",\"perms\":\"\",\"type\":1,\"icon\":\"ChatDotRound\",\"orderNum\":8}]', 6, '192.168.0.136', '2026-04-01 16:52:27');
INSERT INTO `sys_log` VALUES (60, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":372,\"parentId\":371,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"messageZx:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 6, '192.168.0.136', '2026-04-01 16:54:20');
INSERT INTO `sys_log` VALUES (61, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":373,\"parentId\":371,\"parentName\":\"\",\"name\":\"注销\",\"url\":\"\",\"perms\":\"messageZx:zhuxiao\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 16:54:56');
INSERT INTO `sys_log` VALUES (62, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":374,\"parentId\":0,\"parentName\":\"\",\"name\":\"订单中心\",\"url\":\"orderCenter\",\"perms\":\"4\",\"type\":1,\"icon\":\"Tickets\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 16:57:20');
INSERT INTO `sys_log` VALUES (63, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":374,\"parentId\":0,\"parentName\":\"\",\"name\":\"订单中心\",\"url\":\"orderCenter\",\"perms\":\" \",\"type\":1,\"icon\":\"Tickets\",\"orderNum\":4}]', 7, '192.168.0.136', '2026-04-01 17:00:17');
INSERT INTO `sys_log` VALUES (64, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":375,\"parentId\":374,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"orderCenter:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 6, '192.168.0.136', '2026-04-01 17:01:00');
INSERT INTO `sys_log` VALUES (65, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":376,\"parentId\":0,\"parentName\":\"\",\"name\":\"车辆品牌\",\"url\":\"vehicleBrand\",\"perms\":\"\",\"type\":1,\"icon\":\"Box\",\"orderNum\":5}]', 7, '192.168.0.136', '2026-04-01 17:02:13');
INSERT INTO `sys_log` VALUES (66, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":377,\"parentId\":376,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"vehicleBrand:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:02:29');
INSERT INTO `sys_log` VALUES (67, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":378,\"parentId\":376,\"parentName\":\"\",\"name\":\"添加\",\"url\":\"\",\"perms\":\"vehicleBrand:add\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:02:47');
INSERT INTO `sys_log` VALUES (68, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":379,\"parentId\":376,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"vehicleBrand:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:03:03');
INSERT INTO `sys_log` VALUES (69, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":380,\"parentId\":376,\"parentName\":\"\",\"name\":\"删除\",\"url\":\"\",\"perms\":\"vehicleBrand:delete\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:03:19');
INSERT INTO `sys_log` VALUES (70, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":381,\"parentId\":0,\"parentName\":\"\",\"name\":\"车辆列表\",\"url\":\"vehicleList\",\"perms\":\"\",\"type\":1,\"icon\":\"Discount\",\"orderNum\":5}]', 7, '192.168.0.136', '2026-04-01 17:04:26');
INSERT INTO `sys_log` VALUES (71, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":382,\"parentId\":381,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"vehicleList:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:04:39');
INSERT INTO `sys_log` VALUES (72, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":361,\"parentId\":0,\"parentName\":\"\",\"name\":\"会员配置\",\"url\":\"coupon\",\"type\":1,\"icon\":\"Ticket\",\"orderNum\":15}]', 7, '192.168.0.136', '2026-04-01 17:07:51');
INSERT INTO `sys_log` VALUES (73, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":363,\"parentId\":361,\"parentName\":\"\",\"name\":\"添加\",\"perms\":\"coupon:add\",\"type\":2}]', 8, '192.168.0.136', '2026-04-01 17:08:29');
INSERT INTO `sys_log` VALUES (74, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":365,\"parentId\":361,\"parentName\":\"\",\"name\":\"删除\",\"perms\":\"coupon:delete\",\"type\":2}]', 8, '192.168.0.136', '2026-04-01 17:09:15');
INSERT INTO `sys_log` VALUES (75, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":364,\"parentId\":361,\"parentName\":\"\",\"name\":\"修改\",\"perms\":\"coupon:update\",\"type\":2}]', 6, '192.168.0.136', '2026-04-01 17:10:50');
INSERT INTO `sys_log` VALUES (76, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":362,\"parentId\":361,\"parentName\":\"\",\"name\":\"查看\",\"perms\":\"coupon:list\",\"type\":2}]', 6, '192.168.0.136', '2026-04-01 17:11:14');
INSERT INTO `sys_log` VALUES (77, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":383,\"parentId\":0,\"parentName\":\"\",\"name\":\"优惠券管理\",\"url\":\"couponYhq\",\"perms\":\"\",\"type\":1,\"icon\":\"CreditCard\",\"orderNum\":9}]', 6, '192.168.0.136', '2026-04-01 17:19:09');
INSERT INTO `sys_log` VALUES (78, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":384,\"parentId\":383,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"couponYhq:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:19:35');
INSERT INTO `sys_log` VALUES (79, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":385,\"parentId\":383,\"parentName\":\"\",\"name\":\"添加\",\"url\":\"\",\"perms\":\"couponYhq:add\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 6, '192.168.0.136', '2026-04-01 17:19:50');
INSERT INTO `sys_log` VALUES (80, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":386,\"parentId\":383,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"couponYhq:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 9, '192.168.0.136', '2026-04-01 17:20:34');
INSERT INTO `sys_log` VALUES (81, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":387,\"parentId\":383,\"parentName\":\"\",\"name\":\"删除\",\"url\":\"\",\"perms\":\"couponYhq:delete\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:21:07');
INSERT INTO `sys_log` VALUES (82, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":388,\"parentId\":383,\"parentName\":\"\",\"name\":\"发布\",\"url\":\"\",\"perms\":\"couponYhq:fabu\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 10, '192.168.0.136', '2026-04-01 17:21:39');
INSERT INTO `sys_log` VALUES (83, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":389,\"parentId\":0,\"parentName\":\"\",\"name\":\"优惠券领取记录\",\"url\":\"couponuser\",\"perms\":\"\",\"type\":1,\"icon\":\"Document\",\"orderNum\":10}]', 8, '192.168.0.136', '2026-04-01 17:22:38');
INSERT INTO `sys_log` VALUES (84, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":390,\"parentId\":389,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"couponuser:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:22:54');
INSERT INTO `sys_log` VALUES (85, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":391,\"parentId\":0,\"parentName\":\"\",\"name\":\"发票管理\",\"url\":\"invoice\",\"perms\":\"\",\"type\":1,\"icon\":\"Collection\",\"orderNum\":11}]', 6, '192.168.0.136', '2026-04-01 17:25:31');
INSERT INTO `sys_log` VALUES (86, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":392,\"parentId\":391,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"invoice:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:25:51');
INSERT INTO `sys_log` VALUES (87, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":393,\"parentId\":391,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"invoice:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 6, '192.168.0.136', '2026-04-01 17:26:10');
INSERT INTO `sys_log` VALUES (88, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":394,\"parentId\":0,\"parentName\":\"\",\"name\":\"商户管理\",\"url\":\"shopsList\",\"perms\":\"\",\"type\":1,\"icon\":\"School\",\"orderNum\":5}]', 6, '192.168.0.136', '2026-04-01 17:27:52');
INSERT INTO `sys_log` VALUES (89, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":395,\"parentId\":394,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"shopsList:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 6, '192.168.0.136', '2026-04-01 17:28:05');
INSERT INTO `sys_log` VALUES (90, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":396,\"parentId\":394,\"parentName\":\"\",\"name\":\"添加\",\"url\":\"\",\"perms\":\"shopsList:add\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:28:21');
INSERT INTO `sys_log` VALUES (91, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":397,\"parentId\":394,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"shopsList:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:28:39');
INSERT INTO `sys_log` VALUES (92, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":398,\"parentId\":394,\"parentName\":\"\",\"name\":\"删除\",\"url\":\"\",\"perms\":\"shopsList:delete\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:28:55');
INSERT INTO `sys_log` VALUES (93, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":399,\"parentId\":394,\"parentName\":\"\",\"name\":\"审核\",\"url\":\"\",\"perms\":\"shopsList:shenhe\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:29:11');
INSERT INTO `sys_log` VALUES (94, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":400,\"parentId\":0,\"parentName\":\"\",\"name\":\"实名认证\",\"url\":\"autonym\",\"perms\":\"\",\"type\":1,\"icon\":\"Camera\",\"orderNum\":4}]', 8, '192.168.0.136', '2026-04-01 17:30:04');
INSERT INTO `sys_log` VALUES (95, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":401,\"parentId\":400,\"parentName\":\"\",\"name\":\"查看\",\"url\":\"\",\"perms\":\"autonym:list\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 9, '192.168.0.136', '2026-04-01 17:30:17');
INSERT INTO `sys_log` VALUES (96, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":402,\"parentId\":400,\"parentName\":\"\",\"name\":\"审核\",\"url\":\"\",\"perms\":\"autonym:shenhe\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:30:32');
INSERT INTO `sys_log` VALUES (97, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":403,\"parentId\":400,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"autonym:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-01 17:30:48');
INSERT INTO `sys_log` VALUES (98, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":404,\"parentId\":400,\"parentName\":\"\",\"name\":\"删除\",\"url\":\"\",\"perms\":\"autonym:delete\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 8, '192.168.0.136', '2026-04-01 17:31:04');
INSERT INTO `sys_log` VALUES (99, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[366,367,350,351,352,353,368,370,369,400,401,402,403,404,374,375,376,378,377,379,380,394,395,396,397,398,399,381,382,354,355,356,357,358,359,360,371,372,373,383,384,385,386,387,388,389,390,391,392,393,361,363,365,362,364,39,83,82,2,18,15,16,17,3,21,19,20,22,4,23,24,25,26,-666666]}]', 377, '192.168.0.136', '2026-04-01 17:31:25');
INSERT INTO `sys_log` VALUES (100, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":405,\"parentId\":0,\"parentName\":\"\",\"name\":\"系统管理\",\"url\":\"\",\"perms\":\"\",\"type\":0,\"icon\":\"Aim\",\"orderNum\":24}]', 7, '192.168.0.136', '2026-04-01 17:32:18');
INSERT INTO `sys_log` VALUES (101, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":2,\"parentId\":405,\"parentName\":\"\",\"name\":\"管理员列表\",\"url\":\"user\",\"type\":1,\"icon\":\"UserFilled\",\"orderNum\":21}]', 9, '192.168.0.136', '2026-04-01 17:32:34');
INSERT INTO `sys_log` VALUES (102, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":3,\"parentId\":405,\"parentName\":\"\",\"name\":\"角色管理\",\"url\":\"role\",\"type\":1,\"icon\":\"User\",\"orderNum\":22}]', 9, '192.168.0.136', '2026-04-01 17:32:43');
INSERT INTO `sys_log` VALUES (103, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":4,\"parentId\":405,\"parentName\":\"\",\"name\":\"菜单管理\",\"url\":\"menu\",\"type\":1,\"icon\":\"Tools\",\"orderNum\":23}]', 7, '192.168.0.136', '2026-04-01 17:32:51');
INSERT INTO `sys_log` VALUES (104, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[366,367,350,351,352,353,368,369,370,400,401,402,403,404,374,375,376,377,378,379,380,381,382,394,395,397,398,399,396,354,358,355,356,357,359,360,371,372,373,383,384,385,386,387,388,389,390,391,392,393,361,364,365,362,363,39,82,83,405,2,15,16,17,18,3,21,19,20,22,4,23,24,25,26,-666666]}]', 379, '192.168.0.136', '2026-04-01 17:33:00');
INSERT INTO `sys_log` VALUES (105, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":376,\"parentId\":0,\"parentName\":\"\",\"name\":\"车辆配置\",\"url\":\"vehicleBrand\",\"type\":1,\"icon\":\"Box\",\"orderNum\":5}]', 19, '192.168.0.136', '2026-04-09 17:24:27');
INSERT INTO `sys_log` VALUES (106, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":406,\"parentId\":381,\"parentName\":\"\",\"name\":\"添加\",\"url\":\"\",\"perms\":\"vehicleList:add\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 23, '192.168.0.136', '2026-04-10 09:36:55');
INSERT INTO `sys_log` VALUES (107, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":407,\"parentId\":381,\"parentName\":\"\",\"name\":\"修改\",\"url\":\"\",\"perms\":\"vehicleList:update\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 9, '192.168.0.136', '2026-04-10 09:37:11');
INSERT INTO `sys_log` VALUES (108, 'nyy', '保存菜单', 'com.sqx.system.controller.SysMenuController.save()', '[{\"menuId\":408,\"parentId\":381,\"parentName\":\"\",\"name\":\"删除\",\"url\":\"\",\"perms\":\"vehicleList:delete\",\"type\":2,\"icon\":\"\",\"orderNum\":1}]', 7, '192.168.0.136', '2026-04-10 09:37:25');
INSERT INTO `sys_log` VALUES (109, 'nyy', '修改菜单', 'com.sqx.system.controller.SysMenuController.update()', '[{\"menuId\":381,\"parentId\":0,\"parentName\":\"\",\"name\":\"车辆管理\",\"url\":\"vehicleList\",\"type\":1,\"icon\":\"Discount\",\"orderNum\":5}]', 13, '192.168.0.136', '2026-04-10 09:37:40');
INSERT INTO `sys_log` VALUES (110, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[366,367,350,351,352,353,368,370,369,374,375,400,401,402,403,404,394,399,395,396,397,398,376,379,377,378,380,381,406,407,408,382,354,358,355,356,357,359,360,371,372,373,383,384,385,386,387,388,389,390,391,392,393,361,364,365,362,363,39,82,83,405,2,15,16,17,18,3,21,19,20,22,4,23,24,25,26,-666666]}]', 447, '192.168.0.136', '2026-04-10 09:37:51');
INSERT INTO `sys_log` VALUES (111, 'nyy', '修改角色', 'com.sqx.system.controller.SysRoleController.update()', '[{\"roleId\":1,\"roleName\":\"超级管理员\",\"remark\":\"超级管理员\",\"createUserId\":13,\"menuIdList\":[366,367,350,351,352,353,368,370,369,374,375,400,401,402,403,404,394,399,395,396,397,398,376,379,377,378,380,381,406,407,408,382,354,358,355,356,357,359,360,371,372,373,383,384,385,386,387,388,389,390,391,392,393,361,364,365,362,363,39,82,83,405,2,15,16,17,18,3,21,19,20,22,4,23,24,25,26,-666666]}]', 389, '192.168.0.136', '2026-04-10 09:38:45');
INSERT INTO `sys_log` VALUES (112, 'admin', '保存用户', 'com.sqx.system.controller.SysUserController.save()', '[{\"userId\":16,\"username\":\"hst\",\"password\":\"fa7d9b93a6783436e5d6470f5d9692839bc45f0d94382b8936a50d79337d4fd7\",\"salt\":\"O4xXFgxxP3MEMKjjfSvU\",\"email\":\"18888888888@163.com\",\"mobile\":\"188888888888\",\"status\":1,\"roleIdList\":[1],\"createUserId\":1,\"createTime\":\"Apr 23, 2026 10:42:25 AM\",\"inviterCode\":\"\"}]', 174, '127.0.0.1', '2026-04-23 10:42:26');
INSERT INTO `sys_log` VALUES (113, 'liuduo', '修改配置', 'com.sqx.system.controller.SysConfigController.update()', '[{\"id\":89,\"paramKey\":\"biz_rental_contract\",\"paramValue\":\"汽车租赁合同\",\"status\":\"1\",\"remark\":\"汽车租赁合同\",\"paramType\":\"biz\",\"paramTypeDesc\":\"业务配置\"}]', 290, '192.168.0.128', '2026-04-23 13:57:10');
INSERT INTO `sys_log` VALUES (114, 'hst', '修改配置', 'com.sqx.system.controller.SysConfigController.update()', '[{\"id\":87,\"paramKey\":\"sys_customer_qrcode\",\"paramValue\":\"https://mydz.xianmxkj.com/file/uploadPath/2025/12/11/484574c26a087b7448a440d2f266c0eb.png\",\"status\":\"1\",\"remark\":\"客服二维码\",\"paramType\":\"sys\",\"paramTypeDesc\":\"系统配置\"}]', 212, '192.168.0.131', '2026-04-23 13:58:15');
INSERT INTO `sys_log` VALUES (115, 'nyy', '修改配置', 'com.sqx.system.controller.SysConfigController.update()', '[{\"id\":113,\"paramKey\":\"shop_rate\",\"paramValue\":\"0.1\",\"status\":\"1\",\"remark\":\"平台抽取商家的佣金比例（0就是不分）\",\"paramType\":\"biz\",\"paramTypeDesc\":\"业务配置\"}]', 208, '127.0.0.1', '2026-04-27 17:49:30');
INSERT INTO `sys_log` VALUES (116, 'nyy', '保存用户', 'com.sqx.system.controller.SysUserController.save()', '[{\"userId\":17,\"username\":\"zww\",\"password\":\"c2200e96a03ef0adffb76a86f513407e8979e7d8dd075483113de0cd0a32bab4\",\"salt\":\"IymuBJXuLf4k8sxHux6x\",\"email\":\"111@163.com\",\"mobile\":\"18329680001\",\"status\":1,\"roleIdList\":[1],\"createUserId\":13,\"createTime\":\"Apr 30, 2026 10:25:03 AM\",\"inviterCode\":\"\"}]', 198, '0:0:0:0:0:0:0:1', '2026-04-30 10:25:04');
INSERT INTO `sys_log` VALUES (117, 'nyy', '修改配置', 'com.sqx.system.controller.SysConfigController.update()', '[{\"id\":136,\"paramKey\":\"upload_information\",\"paramValue\":\"5\",\"status\":\"1\",\"remark\":\"最晚多长时间可上传违章信息（天）\",\"paramType\":\"biz\",\"paramTypeDesc\":\"业务配置\"}]', 197, '127.0.0.1', '2026-04-30 10:47:08');
INSERT INTO `sys_log` VALUES (118, 'nyy', '修改配置', 'com.sqx.system.controller.SysConfigController.update()', '[{\"id\":89,\"paramKey\":\"biz_rental_contract\",\"paramValue\":\"汽车租赁合同\",\"status\":\"1\",\"remark\":\"汽车租赁合同\",\"paramType\":\"biz\",\"paramTypeDesc\":\"业务配置\"}]', 359, '0:0:0:0:0:0:0:1', '2026-06-05 16:47:05');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(0) NULL DEFAULT NULL COMMENT '父菜单ID，一级菜单为0',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单名称',
  `url` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单URL',
  `perms` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '授权(多个用逗号分隔，如：user:list,user:create)',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型   0：目录   1：菜单   2：按钮',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '菜单图标',
  `order_num` int(0) NULL DEFAULT NULL COMMENT '排序',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 409 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '菜单管理' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (2, 405, '管理员列表', 'user', NULL, 1, 'UserFilled', 21);
INSERT INTO `sys_menu` VALUES (3, 405, '角色管理', 'role', NULL, 1, 'User', 22);
INSERT INTO `sys_menu` VALUES (4, 405, '菜单管理', 'menu', NULL, 1, 'Tools', 23);
INSERT INTO `sys_menu` VALUES (15, 2, '查看', NULL, 'sys:user:list,sys:user:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (16, 2, '新增', NULL, 'sys:user:save,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (17, 2, '修改', NULL, 'sys:user:update,sys:role:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (18, 2, '删除', NULL, 'sys:user:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (19, 3, '查看', NULL, 'sys:role:list,sys:role:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (20, 3, '新增', NULL, 'sys:role:save,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (21, 3, '修改', NULL, 'sys:role:update,sys:menu:list', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (22, 3, '删除', NULL, 'sys:role:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (23, 4, '查看', NULL, 'sys:menu:list,sys:menu:info', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (24, 4, '新增', NULL, 'sys:menu:save,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (25, 4, '修改', NULL, 'sys:menu:update,sys:menu:select', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (26, 4, '删除', NULL, 'sys:menu:delete', 2, NULL, 0);
INSERT INTO `sys_menu` VALUES (39, 0, '系统配置', 'allocationList', '', 1, 'Setting', 20);
INSERT INTO `sys_menu` VALUES (82, 39, '查看', '', 'allocationList:list', 2, '', 0);
INSERT INTO `sys_menu` VALUES (83, 39, '修改', '', 'allocationList:update', 2, '', 0);
INSERT INTO `sys_menu` VALUES (350, 0, '用户中心', 'userList', NULL, 1, 'Avatar', 2);
INSERT INTO `sys_menu` VALUES (351, 350, '查看', NULL, 'userList:list', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (352, 350, '修改', NULL, 'userList:update', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (353, 350, '删除', NULL, 'userList:delete', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (354, 0, '首页装修', 'bannerList', NULL, 1, 'Help', 6);
INSERT INTO `sys_menu` VALUES (355, 354, '查看', NULL, 'bannerList:list', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (356, 354, '添加', NULL, 'bannerList:add', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (357, 354, '修改', NULL, 'bannerList:update', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (358, 354, '删除', NULL, 'bannerList:delete', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (359, 0, '消息中心', 'message', NULL, 1, 'ChatDotSquare', 7);
INSERT INTO `sys_menu` VALUES (360, 359, '查看', NULL, 'message:list', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (361, 0, '会员配置', 'coupon', NULL, 1, 'Ticket', 15);
INSERT INTO `sys_menu` VALUES (362, 361, '查看', NULL, 'coupon:list', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (363, 361, '添加', NULL, 'coupon:add', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (364, 361, '修改', NULL, 'coupon:update', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (365, 361, '删除', NULL, 'coupon:delete', 2, NULL, NULL);
INSERT INTO `sys_menu` VALUES (366, 0, '数据中心', 'home', NULL, 1, 'Calendar', 1);
INSERT INTO `sys_menu` VALUES (367, 366, '查看', NULL, 'home:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (368, 0, '财务中心', 'financeList', NULL, 1, 'Money', 3);
INSERT INTO `sys_menu` VALUES (369, 368, '查看', NULL, 'financeList:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (370, 368, '审核', NULL, 'financeList:shehe', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (371, 0, '注销中心', 'messageZx', NULL, 1, 'ChatDotRound', 8);
INSERT INTO `sys_menu` VALUES (372, 371, '查看', NULL, 'messageZx:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (373, 371, '注销', NULL, 'messageZx:zhuxiao', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (374, 0, '订单中心', 'orderCenter', ' ', 1, 'Tickets', 4);
INSERT INTO `sys_menu` VALUES (375, 374, '查看', NULL, 'orderCenter:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (376, 0, '车辆配置', 'vehicleBrand', NULL, 1, 'Box', 5);
INSERT INTO `sys_menu` VALUES (377, 376, '查看', NULL, 'vehicleBrand:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (378, 376, '添加', NULL, 'vehicleBrand:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (379, 376, '修改', NULL, 'vehicleBrand:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (380, 376, '删除', NULL, 'vehicleBrand:delete', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (381, 0, '车辆管理', 'vehicleList', NULL, 1, 'Discount', 5);
INSERT INTO `sys_menu` VALUES (382, 381, '查看', NULL, 'vehicleList:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (383, 0, '优惠券管理', 'couponYhq', NULL, 1, 'CreditCard', 9);
INSERT INTO `sys_menu` VALUES (384, 383, '查看', NULL, 'couponYhq:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (385, 383, '添加', NULL, 'couponYhq:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (386, 383, '修改', NULL, 'couponYhq:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (387, 383, '删除', NULL, 'couponYhq:delete', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (388, 383, '发布', NULL, 'couponYhq:fabu', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (389, 0, '优惠券领取记录', 'couponuser', NULL, 1, 'Document', 10);
INSERT INTO `sys_menu` VALUES (390, 389, '查看', NULL, 'couponuser:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (391, 0, '发票管理', 'invoice', NULL, 1, 'Collection', 11);
INSERT INTO `sys_menu` VALUES (392, 391, '查看', NULL, 'invoice:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (393, 391, '修改', NULL, 'invoice:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (394, 0, '商户管理', 'shopsList', NULL, 1, 'School', 5);
INSERT INTO `sys_menu` VALUES (395, 394, '查看', NULL, 'shopsList:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (396, 394, '添加', NULL, 'shopsList:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (397, 394, '修改', NULL, 'shopsList:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (398, 394, '删除', NULL, 'shopsList:delete', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (399, 394, '审核', NULL, 'shopsList:shenhe', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (400, 0, '实名认证', 'autonym', NULL, 1, 'Camera', 4);
INSERT INTO `sys_menu` VALUES (401, 400, '查看', NULL, 'autonym:list', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (402, 400, '审核', NULL, 'autonym:shenhe', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (403, 400, '修改', NULL, 'autonym:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (404, 400, '删除', NULL, 'autonym:delete', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (405, 0, '系统管理', NULL, NULL, 0, 'Aim', 24);
INSERT INTO `sys_menu` VALUES (406, 381, '添加', NULL, 'vehicleList:add', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (407, 381, '修改', NULL, 'vehicleList:update', 2, NULL, 1);
INSERT INTO `sys_menu` VALUES (408, 381, '删除', NULL, 'vehicleList:delete', 2, NULL, 1);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `role_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '角色名称',
  `remark` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '备注',
  `create_user_id` bigint(0) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '角色' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', '超级管理员', 13, '2020-08-10 14:28:56');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(0) NULL DEFAULT NULL COMMENT '角色ID',
  `menu_id` bigint(0) NULL DEFAULT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 629 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '角色与菜单对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (551, 1, 366);
INSERT INTO `sys_role_menu` VALUES (552, 1, 367);
INSERT INTO `sys_role_menu` VALUES (553, 1, 350);
INSERT INTO `sys_role_menu` VALUES (554, 1, 351);
INSERT INTO `sys_role_menu` VALUES (555, 1, 352);
INSERT INTO `sys_role_menu` VALUES (556, 1, 353);
INSERT INTO `sys_role_menu` VALUES (557, 1, 368);
INSERT INTO `sys_role_menu` VALUES (558, 1, 370);
INSERT INTO `sys_role_menu` VALUES (559, 1, 369);
INSERT INTO `sys_role_menu` VALUES (560, 1, 374);
INSERT INTO `sys_role_menu` VALUES (561, 1, 375);
INSERT INTO `sys_role_menu` VALUES (562, 1, 400);
INSERT INTO `sys_role_menu` VALUES (563, 1, 401);
INSERT INTO `sys_role_menu` VALUES (564, 1, 402);
INSERT INTO `sys_role_menu` VALUES (565, 1, 403);
INSERT INTO `sys_role_menu` VALUES (566, 1, 404);
INSERT INTO `sys_role_menu` VALUES (567, 1, 394);
INSERT INTO `sys_role_menu` VALUES (568, 1, 399);
INSERT INTO `sys_role_menu` VALUES (569, 1, 395);
INSERT INTO `sys_role_menu` VALUES (570, 1, 396);
INSERT INTO `sys_role_menu` VALUES (571, 1, 397);
INSERT INTO `sys_role_menu` VALUES (572, 1, 398);
INSERT INTO `sys_role_menu` VALUES (573, 1, 376);
INSERT INTO `sys_role_menu` VALUES (574, 1, 379);
INSERT INTO `sys_role_menu` VALUES (575, 1, 377);
INSERT INTO `sys_role_menu` VALUES (576, 1, 378);
INSERT INTO `sys_role_menu` VALUES (577, 1, 380);
INSERT INTO `sys_role_menu` VALUES (578, 1, 381);
INSERT INTO `sys_role_menu` VALUES (579, 1, 406);
INSERT INTO `sys_role_menu` VALUES (580, 1, 407);
INSERT INTO `sys_role_menu` VALUES (581, 1, 408);
INSERT INTO `sys_role_menu` VALUES (582, 1, 382);
INSERT INTO `sys_role_menu` VALUES (583, 1, 354);
INSERT INTO `sys_role_menu` VALUES (584, 1, 358);
INSERT INTO `sys_role_menu` VALUES (585, 1, 355);
INSERT INTO `sys_role_menu` VALUES (586, 1, 356);
INSERT INTO `sys_role_menu` VALUES (587, 1, 357);
INSERT INTO `sys_role_menu` VALUES (588, 1, 359);
INSERT INTO `sys_role_menu` VALUES (589, 1, 360);
INSERT INTO `sys_role_menu` VALUES (590, 1, 371);
INSERT INTO `sys_role_menu` VALUES (591, 1, 372);
INSERT INTO `sys_role_menu` VALUES (592, 1, 373);
INSERT INTO `sys_role_menu` VALUES (593, 1, 383);
INSERT INTO `sys_role_menu` VALUES (594, 1, 384);
INSERT INTO `sys_role_menu` VALUES (595, 1, 385);
INSERT INTO `sys_role_menu` VALUES (596, 1, 386);
INSERT INTO `sys_role_menu` VALUES (597, 1, 387);
INSERT INTO `sys_role_menu` VALUES (598, 1, 388);
INSERT INTO `sys_role_menu` VALUES (599, 1, 389);
INSERT INTO `sys_role_menu` VALUES (600, 1, 390);
INSERT INTO `sys_role_menu` VALUES (601, 1, 391);
INSERT INTO `sys_role_menu` VALUES (602, 1, 392);
INSERT INTO `sys_role_menu` VALUES (603, 1, 393);
INSERT INTO `sys_role_menu` VALUES (604, 1, 361);
INSERT INTO `sys_role_menu` VALUES (605, 1, 364);
INSERT INTO `sys_role_menu` VALUES (606, 1, 365);
INSERT INTO `sys_role_menu` VALUES (607, 1, 362);
INSERT INTO `sys_role_menu` VALUES (608, 1, 363);
INSERT INTO `sys_role_menu` VALUES (609, 1, 39);
INSERT INTO `sys_role_menu` VALUES (610, 1, 82);
INSERT INTO `sys_role_menu` VALUES (611, 1, 83);
INSERT INTO `sys_role_menu` VALUES (612, 1, 405);
INSERT INTO `sys_role_menu` VALUES (613, 1, 2);
INSERT INTO `sys_role_menu` VALUES (614, 1, 15);
INSERT INTO `sys_role_menu` VALUES (615, 1, 16);
INSERT INTO `sys_role_menu` VALUES (616, 1, 17);
INSERT INTO `sys_role_menu` VALUES (617, 1, 18);
INSERT INTO `sys_role_menu` VALUES (618, 1, 3);
INSERT INTO `sys_role_menu` VALUES (619, 1, 21);
INSERT INTO `sys_role_menu` VALUES (620, 1, 19);
INSERT INTO `sys_role_menu` VALUES (621, 1, 20);
INSERT INTO `sys_role_menu` VALUES (622, 1, 22);
INSERT INTO `sys_role_menu` VALUES (623, 1, 4);
INSERT INTO `sys_role_menu` VALUES (624, 1, 23);
INSERT INTO `sys_role_menu` VALUES (625, 1, 24);
INSERT INTO `sys_role_menu` VALUES (626, 1, 25);
INSERT INTO `sys_role_menu` VALUES (627, 1, 26);
INSERT INTO `sys_role_menu` VALUES (628, 1, -666666);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT,
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '用户名',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '盐',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `status` tinyint(0) NULL DEFAULT NULL COMMENT '状态  0：禁用   1：正常',
  `create_user_id` bigint(0) NULL DEFAULT NULL COMMENT '创建者ID',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `inviter_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL,
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `username`(`username`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '1cc7f0f4e29524bfbfb2a299dde135e6ebad047b2c0ef70eceb7fbc198293927', 'YKJpTRPDurwTYVsIhd0P', 'root', '13612345678', 1, 1, '2016-11-11 11:11:11', NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户ID',
  `role_id` bigint(0) NULL DEFAULT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户与角色对应关系' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1, 1);
INSERT INTO `sys_user_role` VALUES (2, 13, 1);
INSERT INTO `sys_user_role` VALUES (4, 14, 1);
INSERT INTO `sys_user_role` VALUES (5, 16, 1);
INSERT INTO `sys_user_role` VALUES (6, 17, 1);

-- ----------------------------
-- Table structure for sys_user_token
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_token`;
CREATE TABLE `sys_user_token`  (
  `user_id` bigint(0) NOT NULL,
  `token` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT 'token',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`user_id`) USING BTREE,
  UNIQUE INDEX `token`(`token`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '系统用户Token' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_token
-- ----------------------------

-- ----------------------------
-- Table structure for tb_coupon
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon`;
CREATE TABLE `tb_coupon`  (
  `coupon_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '优惠券ID',
  `coupon_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券图片',
  `valid_days` int(0) NOT NULL COMMENT '有效天数',
  `min_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '满减门槛金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠金额',
  `delete_flag` tinyint(0) NULL DEFAULT 0 COMMENT '逻辑删除：0-未删除，-1-已删除',
  `is_enable` tinyint(0) NULL DEFAULT 0 COMMENT '是否启用：0-未启用，1-已启用',
  `coupon_type` tinyint(0) NULL DEFAULT 0 COMMENT '使用范围：0-全部可用，1-立即用车，2-预约用车',
  `max_receive` int(0) NULL DEFAULT 0 COMMENT '每人限领数量（0表示不限制）',
  `coupon_num` int(0) NULL DEFAULT 0 COMMENT '总发放数量',
  PRIMARY KEY (`coupon_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '优惠券模板' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_coupon
-- ----------------------------

-- ----------------------------
-- Table structure for tb_coupon_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_coupon_user`;
CREATE TABLE `tb_coupon_user`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `coupon_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_picture` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券图片',
  `create_time` datetime(0) NOT NULL COMMENT '领取时间',
  `employ_time` datetime(0) NULL DEFAULT NULL COMMENT '使用时间',
  `expiration_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `min_money` decimal(10, 2) NULL DEFAULT NULL COMMENT '满减门槛金额',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠金额',
  `status` tinyint(0) NULL DEFAULT 0 COMMENT '状态：0-正常，1-已使用，2-已失效',
  `valid_days` int(0) NULL DEFAULT NULL COMMENT '有效天数',
  `coupon_id` bigint(0) NULL DEFAULT NULL COMMENT '优惠券模板ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户优惠券领取记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_coupon_user
-- ----------------------------

-- ----------------------------
-- Table structure for tb_user
-- ----------------------------
DROP TABLE IF EXISTS `tb_user`;
CREATE TABLE `tb_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户id',
  `user_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '手机号',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '头像',
  `sex` int(0) NULL DEFAULT NULL COMMENT '性别 1男 2女',
  `age` int(0) NULL DEFAULT NULL COMMENT '年龄',
  `ma_open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户端小程序openId',
  `mp_open_id` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '用户端公众号openId',
  `password` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '密码',
  `salt` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '加密盐',
  `apple_id` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '苹果id',
  `sys_phone` int(0) NULL DEFAULT NULL COMMENT '手机类型 1安卓 2ios',
  `status` int(0) NULL DEFAULT 1 COMMENT '状态 1正常 2禁用',
  `platform` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '来源 APP 小程序  公众号',
  `cid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'app推送id',
  `is_send_msg` int(0) NULL DEFAULT NULL COMMENT '是否推送消息',
  `wx_img` varchar(600) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '微信提现图片',
  `user_type` int(0) NULL DEFAULT 0 COMMENT '用户类型',
  `is_vip` int(0) NULL DEFAULT 0 COMMENT '是否是会员(0不是 1是)',
  `vip_end_time` datetime(0) NULL DEFAULT NULL COMMENT 'vip到期时间',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `invitation_code` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邀请码',
  `superior_invitation_code` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '邀请人的邀请码',
  `id_card` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证号码',
  `inviter_Id` bigint(0) NULL DEFAULT NULL COMMENT '邀请人ID',
  `commission_rate` decimal(10, 2) NULL DEFAULT NULL COMMENT '佣金比例',
  `union_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT 'union_id',
  `points` int(0) NULL DEFAULT 0 COMMENT '积分',
  `clientid` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '个推id',
  `zhi_fu_bao_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝名称',
  `zhi_fu_bao` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '支付宝账号',
  `divide_scale` decimal(10, 2) NULL DEFAULT NULL COMMENT '下级抽佣比例',
  `divide_two_scale` decimal(10, 2) NULL DEFAULT NULL COMMENT '二级抽佣比例',
  `is_delete` int(0) NULL DEFAULT NULL COMMENT '是否删除：0否 1是',
  `inviter_inviter_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邀请人上级的邀请码',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 45 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tb_user
-- ----------------------------

-- ----------------------------
-- Table structure for user_address
-- ----------------------------
DROP TABLE IF EXISTS `user_address`;
CREATE TABLE `user_address`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '关联用户ID',
  `receiver_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `receiver_phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `province_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省份编码',
  `city_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '城市编码',
  `district_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区县编码',
  `detail_address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '详细地址',
  `postal_code` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '邮政编码',
  `longitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '经度',
  `latitude` decimal(10, 6) NULL DEFAULT NULL COMMENT '纬度',
  `is_default` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否默认地址：0-否，1-是',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `province` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '区',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id`) USING BTREE,
  INDEX `idx_user_default`(`user_id`, `is_default`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户地址' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_address
-- ----------------------------

-- ----------------------------
-- Table structure for user_authentication
-- ----------------------------
DROP TABLE IF EXISTS `user_authentication`;
CREATE TABLE `user_authentication`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '真实姓名',
  `id_card` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '身份证号',
  `gender` int(0) NULL DEFAULT NULL COMMENT '性别 1=男 2=女',
  `contact` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '联系方式',
  `id_card_front` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '身份证正面',
  `id_card_back` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '身份证反面',
  `credential` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '证书',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1=待审核 2=通过 3=拒绝',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '审核理由',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户实名认证' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_authentication
-- ----------------------------

-- ----------------------------
-- Table structure for user_coupon
-- ----------------------------
DROP TABLE IF EXISTS `user_coupon`;
CREATE TABLE `user_coupon`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(0) NULL DEFAULT NULL COMMENT '用户id',
  `coupon_id` bigint(0) NULL DEFAULT NULL COMMENT '优惠券id',
  `coupon_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券名称',
  `coupon_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '优惠券图片',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券金额',
  `min_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '优惠券可使用订单最低金额',
  `status` int(0) NULL DEFAULT NULL COMMENT '优惠券状态 0正常  1已使用  2已失效',
  `expire_day` int(0) NULL DEFAULT NULL COMMENT '有效天数',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券过期时间',
  `use_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券使用时间',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '优惠券领取时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 170 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户优惠券表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_coupon
-- ----------------------------

-- ----------------------------
-- Table structure for user_driver_info
-- ----------------------------
DROP TABLE IF EXISTS `user_driver_info`;
CREATE TABLE `user_driver_info`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '姓名',
  `id_card` varchar(18) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '身份证号',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL COMMENT '手机号',
  `is_default` tinyint(1) NOT NULL DEFAULT 0 COMMENT '是否默认: 0-否, 1-是',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用车人信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_driver_info
-- ----------------------------

-- ----------------------------
-- Table structure for user_invite
-- ----------------------------
DROP TABLE IF EXISTS `user_invite`;
CREATE TABLE `user_invite`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `invited_user_id` bigint(0) NOT NULL COMMENT '被邀请的用户id',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户邀请信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_invite
-- ----------------------------

-- ----------------------------
-- Table structure for user_money_details
-- ----------------------------
DROP TABLE IF EXISTS `user_money_details`;
CREATE TABLE `user_money_details`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '钱包详情id',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '用户id',
  `by_user_id` int(0) NULL DEFAULT NULL COMMENT '邀请用户id',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '标题',
  `classify` int(0) NULL DEFAULT NULL COMMENT '用途 0充值余额 1支付订单 3下级分成 4退款 5信用分 6金币',
  `type` int(0) NULL DEFAULT NULL COMMENT '类型 1增加 2减少',
  `state` int(0) NULL DEFAULT 1 COMMENT '状态 1待支付 2已到账 3取消',
  `money` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `content` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '内容',
  `create_time` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL COMMENT '创建时间',
  `user_level` int(0) NULL DEFAULT NULL COMMENT '1一级 2二级',
  `relation_id` int(0) NULL DEFAULT NULL COMMENT '关联id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2685 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci COMMENT = '用户钱包明细' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_money_details
-- ----------------------------

-- ----------------------------
-- Table structure for user_payment_record
-- ----------------------------
DROP TABLE IF EXISTS `user_payment_record`;
CREATE TABLE `user_payment_record`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '支付记录ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `order_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '业务订单号（如会员订单、商品订单）',
  `payment_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付单号（系统生成，全局唯一）',
  `trade_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '第三方支付流水号（微信/支付宝等）',
  `amount` decimal(12, 2) NOT NULL COMMENT '支付金额（单位：元）',
  `payment_channel` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '支付渠道: wx=微信, ali=支付宝, paypal=PayPal, stripe=Stripe, balance=余额支付',
  `payment_method` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付方式: APP, WAP, JSAPI, NATIVE, QR_CODE 等',
  `biz_type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '业务类型: vip=会员购买, order=订单支付, recharge=充值',
  `status` tinyint(0) NOT NULL DEFAULT 0 COMMENT '支付状态: 0=待支付, 1=支付成功, 2=已关闭, 3=支付失败, 4=退款中, 5=已退款',
  `client_type` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '客户端类型: iOS, Android, Web, MiniProgram, PC',
  `ip_address` varchar(45) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '支付发起IP（支持IPv6）',
  `pay_time` datetime(0) NULL DEFAULT NULL COMMENT '支付成功时间',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `notify_count` int(0) NULL DEFAULT 0 COMMENT '支付回调通知次数',
  `last_notify_time` datetime(0) NULL DEFAULT NULL COMMENT '最后一次回调时间',
  `extra` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '扩展字段（JSON格式，如设备信息、支付参数）',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户支付记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_payment_record
-- ----------------------------

-- ----------------------------
-- Table structure for user_wallet
-- ----------------------------
DROP TABLE IF EXISTS `user_wallet`;
CREATE TABLE `user_wallet`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '钱包ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID，全局唯一',
  `amount` decimal(12, 2) NOT NULL COMMENT '钱包余额（单位：元）',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '最后更新时间',
  `shop_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '商户金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 45 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户钱包主表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_wallet
-- ----------------------------

-- ----------------------------
-- Table structure for user_wallet_transaction
-- ----------------------------
DROP TABLE IF EXISTS `user_wallet_transaction`;
CREATE TABLE `user_wallet_transaction`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '交易记录ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `transaction_type` tinyint(0) NOT NULL COMMENT '交易类型: 1=充值, 2=消费, 3=退款, 4=提现, 5=系统调整',
  `amount` decimal(12, 2) NOT NULL COMMENT '交易金额（正数）',
  `direction` tinyint(0) NOT NULL COMMENT '资金流向: 1=收入, 2=支出',
  `biz_type` tinyint(0) NULL DEFAULT NULL COMMENT '业务类型: 1=缴纳保证金, 4=提现, 5=退款',
  `biz_id` bigint(0) NULL DEFAULT NULL COMMENT '关联业务ID（如订单ID、会员订单ID）',
  `status` tinyint(0) NOT NULL DEFAULT 2 COMMENT '状态: 1=待处理, 2=已完成, 3=已取消, 4=失败',
  `title` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '交易标题',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '交易描述',
  `create_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '最后更新时间',
  `extra_data` json NULL COMMENT '扩展信息（如支付方式、渠道等）',
  `type` int(0) NULL DEFAULT NULL COMMENT '1用户  2商户',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 194 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '用户钱包交易记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user_wallet_transaction
-- ----------------------------

-- ----------------------------
-- Table structure for verify_code
-- ----------------------------
DROP TABLE IF EXISTS `verify_code`;
CREATE TABLE `verify_code`  (
  `id` bigint(0) NOT NULL COMMENT 'id',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '手机号',
  `code` varchar(12) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '验证码',
  `status` tinyint(1) NOT NULL COMMENT '状态 1: 未使用 2: 已使用',
  `expire_time` datetime(0) NULL DEFAULT NULL COMMENT '过期时间',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '验证码' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of verify_code
-- ----------------------------

-- ----------------------------
-- Table structure for vip_plan
-- ----------------------------
DROP TABLE IF EXISTS `vip_plan`;
CREATE TABLE `vip_plan`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '会员名称',
  `month` int(0) NULL DEFAULT NULL COMMENT '月数',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '会员价格',
  `original_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '原价',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '会员套餐' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_plan
-- ----------------------------
INSERT INTO `vip_plan` VALUES (2, '月卡', 1, 0.01, 100.00, 1, '2025-08-07 16:50:06', '2024-07-15 09:23:37');
INSERT INTO `vip_plan` VALUES (3, '季卡', 3, 30.00, 200.00, 2, '2025-08-07 16:50:06', '2023-07-14 11:15:27');
INSERT INTO `vip_plan` VALUES (4, '年卡', 12, 120.00, 300.00, 3, '2025-08-07 16:50:06', '2023-07-14 11:15:41');

-- ----------------------------
-- Table structure for vip_rights
-- ----------------------------
DROP TABLE IF EXISTS `vip_rights`;
CREATE TABLE `vip_rights`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `img` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '图标',
  `name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '名称',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '会员特权' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of vip_rights
-- ----------------------------

-- ----------------------------
-- Table structure for withdraw_record
-- ----------------------------
DROP TABLE IF EXISTS `withdraw_record`;
CREATE TABLE `withdraw_record`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` bigint(0) NOT NULL COMMENT '用户id',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '金额',
  `actual_amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '实际到账金额',
  `service_fee` decimal(10, 2) NULL DEFAULT NULL COMMENT '手续费',
  `status` int(0) NULL DEFAULT NULL COMMENT '状态 1发起提现 2提现成功 3拒绝提现',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '拒绝理由',
  `account_type` int(0) NULL DEFAULT NULL COMMENT '提现账户 1微信 2支付宝',
  `withdraw_time` datetime(0) NULL DEFAULT NULL COMMENT '转账时间',
  `create_time` datetime(0) NOT NULL COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `type` tinyint(1) NULL DEFAULT NULL COMMENT '1=用户 2=商户',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 27 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '提现记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of withdraw_record
-- ----------------------------

-- ----------------------------
-- Table structure for withdrawal_account
-- ----------------------------
DROP TABLE IF EXISTS `withdrawal_account`;
CREATE TABLE `withdrawal_account`  (
  `id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `account_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL DEFAULT NULL COMMENT '账户名称',
  `account_number` text CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NOT NULL COMMENT '账户账号',
  `type` tinyint(0) NOT NULL COMMENT '账户类型: 1 微信 2 支付宝',
  `create_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` datetime(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 27 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '提现账号' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of withdrawal_account
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
