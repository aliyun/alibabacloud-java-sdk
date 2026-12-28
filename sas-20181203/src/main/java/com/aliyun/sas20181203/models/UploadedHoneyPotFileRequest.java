// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UploadedHoneyPotFileRequest extends TeaModel {
    /**
     * <p>The FileKey used to upload the file.</p>
     * <blockquote>
     * <p>Format: HONEYPOT_FILE/{timestamp}_{custom file name}</p>
     * </blockquote>
     * <p>You must obtain this value from GetHoneyPotUploadPolicyInfo by using the returned Data.Key. Do not construct this value based on the format. Obtain the upload policy first, use the policy to upload the file, and then call this operation to register the upload result.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>HONEYPOT_FILE/1601097845544644_********</p>
     */
    @NameInMap("FileKey")
    public String fileKey;

    /**
     * <p>The name of the uploaded file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>trojan.zip</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>The type of the file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>application/zip</p>
     */
    @NameInMap("FileType")
    public String fileType;

    /**
     * <p>The name of the honeypot image.</p>
     * <p>To obtain a valid value, call ListAvailableHoneypot and use the HoneypotImageName field in the response.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ruoyi</p>
     */
    @NameInMap("HoneypotImageName")
    public String honeypotImageName;

    /**
     * <p>The language type for sending requests and receiving messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese</li>
     * <li><strong>en</strong>: English</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The ID of the honeypot management node.</p>
     * <blockquote>
     * <p>Call the <a href="~~ListHoneypotNode~~">ListHoneypotNode</a> operation to obtain this value.
     * Note: This parameter is actually required. If you do not specify this parameter, the API returns InvalidParam(400). Call ListHoneypotNode to obtain a valid NodeId.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cc427e14-f257-4670-9d2b-d83bbbe*****</p>
     */
    @NameInMap("NodeId")
    public String nodeId;

    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The template prompt for the uploaded file.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;help&quot;:&quot;.zip&quot;,&quot;label&quot;:&quot;file&quot;,&quot;type&quot;:&quot;file&quot;,&quot;key&quot;:&quot;ftpfiles.zip&quot;}</p>
     */
    @NameInMap("TemplateExtra")
    public String templateExtra;

    public static UploadedHoneyPotFileRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadedHoneyPotFileRequest self = new UploadedHoneyPotFileRequest();
        return TeaModel.build(map, self);
    }

    public UploadedHoneyPotFileRequest setFileKey(String fileKey) {
        this.fileKey = fileKey;
        return this;
    }
    public String getFileKey() {
        return this.fileKey;
    }

    public UploadedHoneyPotFileRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public UploadedHoneyPotFileRequest setFileType(String fileType) {
        this.fileType = fileType;
        return this;
    }
    public String getFileType() {
        return this.fileType;
    }

    public UploadedHoneyPotFileRequest setHoneypotImageName(String honeypotImageName) {
        this.honeypotImageName = honeypotImageName;
        return this;
    }
    public String getHoneypotImageName() {
        return this.honeypotImageName;
    }

    public UploadedHoneyPotFileRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UploadedHoneyPotFileRequest setNodeId(String nodeId) {
        this.nodeId = nodeId;
        return this;
    }
    public String getNodeId() {
        return this.nodeId;
    }

    public UploadedHoneyPotFileRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public UploadedHoneyPotFileRequest setTemplateExtra(String templateExtra) {
        this.templateExtra = templateExtra;
        return this;
    }
    public String getTemplateExtra() {
        return this.templateExtra;
    }

}
