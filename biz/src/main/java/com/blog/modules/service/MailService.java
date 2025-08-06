package com.blog.modules.service;

/**
 * @Description: 邮件相关接口
 * @Author: hwk
 * @Date: 2025-04-03 11:20
 * @Version: 1.0
 **/
public interface MailService {

    /**
     * 发送邮件
     *
     * @param to      收件人Email地址，多个收件人以,（英文逗号）隔开
     * @param subject 邮件主题
     * @param content 发送内容(普通文本、html内容)
     * @return 是否发送成功
     */
    boolean sendMail(String to, String subject, String content);

    /**
     * 发送带附件的邮件
     *
     * @param to       收件人Email地址，多个收件人以,（英文逗号）隔开
     * @param subject  邮件主题
     * @param content  发送内容
     * @param filePath 附件路径
     * @return 是否发送成功
     */
    boolean sendAttachmentsMail(String to, String subject, String content, String filePath);

    /**
     * 发送正文中有静态资源（图片）的邮件(系统发送)
     *
     * @param to      收件人Email地址，多个收件人以,（英文逗号）隔开
     * @param subject 邮件主题
     * @param content 发送内容
     * @param rscPath 静态资源路径
     * @param rscId   contentId
     * @return 是否发送成功
     */
    boolean sendInlineResourceMail(String to,  String subject, String content, String rscPath, String rscId);
}
