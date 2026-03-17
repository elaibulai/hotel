/*
 Navicat Premium Dump SQL

 Source Server         : 我
 Source Server Type    : MySQL
 Source Server Version : 50724 (5.7.24)
 Source Host           : localhost:3306
 Source Schema         : web-dev

 Target Server Type    : MySQL
 Target Server Version : 50724 (5.7.24)
 File Encoding         : 65001

 Date: 25/12/2025 16:10:49
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `type_name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `type_price` decimal(10, 2) NULL DEFAULT NULL,
  `type_people` int(255) NULL DEFAULT NULL,
  `type_num` int(11) NULL DEFAULT NULL,
  `type_able` int(11) NULL DEFAULT NULL,
  `type_remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  `type_img` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of type
-- ----------------------------
INSERT INTO `type` VALUES (1, '未来风单人间', 388.00, 1, 3, 1, '「穿梭次元边界，栖居未来美学空间」以科技感与未来美学为核心设计，极简线条搭配冷调光影，打造沉浸式未来旅居体验。智能感应灯光、悬浮式家具与全景投影系统，将科技融入日常休憩；单人床采用人体工学设计，搭配可调节氛围灯，兼具舒适与酷炫感。适合追求个性、热爱潮流的年轻旅行者，在科技与美学的碰撞中，开启不一样的居住体验。', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251206115038191203.webp');
INSERT INTO `type` VALUES (2, '简约大床房', 488.00, 2, 2, 2, '「删繁就简，邂逅纯粹休憩之美」遵循 “少即是多” 的设计理念，以素净色调、流畅线条勾勒出通透舒适的空间。超大尺寸大床搭配柔软床品，是放松身心的核心区域；无多余装饰的墙面的搭配原木色家具，尽显自然质感。房间配套齐全且布局合理，兼顾休憩与日常便捷需求，适合偏爱简约格调、追求身心放松的旅行者，在纯粹的空间里，卸下疲惫，重拾平静。', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251206115125810166.jpg');
INSERT INTO `type` VALUES (3, '标准双人间', 288.00, 2, 4, 4, '「温馨伴居，解锁双人旅居暖意」经典双人布局兼顾实用性与舒适度，宽幅双人床搭配亲肤床品，让同行之人皆能拥有优质睡眠。房间整体色调柔和雅致，配备独立卫浴、壁挂电视与便捷收纳空间，无繁杂装饰却处处透着温馨。无论是情侣同行、好友结伴还是亲子出游，都能在简约温馨的氛围中，享受相伴的美好休憩时刻。', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251206115209871703.webp');
INSERT INTO `type` VALUES (4, '标准单人间', 188.00, 1, 6, 6, '「简约不简致，独处亦自在」精心打造的实用型空间，以清爽色调与合理布局，最大化提升居住舒适度。单人床柔软贴合身形，搭配简约书桌与收纳柜，兼顾休憩与轻办公需求。房间通风通透，配套设施齐全，无冗余设计却尽显贴心，适合单人出行、商务出差或短期旅居，用恰到好处的空间，承载每一段自在时光。', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251206115250320299.webp');
INSERT INTO `type` VALUES (5, '豪华套房', 1888.00, 2, 1, 0, '「尊享奢适旅居体验，解锁品质休憩新维度」超大空间布局融合雅致格调与实用设计，全景落地窗将光影与景致无缝纳入室内。配备独立会客厅、步入式衣帽间与奢华卫浴系统，甄选高支棉床品与定制家具，每一处细节都彰显品质。无论是商务宴请的从容待客，还是家庭出行的舒适休憩，都能满足高端旅居需求，让每一次入住都成为难忘的奢享之旅。', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251206115342304435.webp');
INSERT INTO `type` VALUES (6, '大房间', 666.00, 2, 4, 4, '好', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251224155203237481.webp');
INSERT INTO `type` VALUES (7, '555', 55.00, 25, 3, 3, '5', 'http://127.0.0.1:8080/pubfile/download/img?fileName=20251225150728071498.avif');

SET FOREIGN_KEY_CHECKS = 1;
