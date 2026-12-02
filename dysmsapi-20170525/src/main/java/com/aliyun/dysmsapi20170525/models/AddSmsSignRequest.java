// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class AddSmsSignRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The description of the SMS signature scenario. The description can be up to 200 characters in length.</p>
     * <p>The description serves as reference information for signature review. A complete description helps reviewers understand your business scenario and improves review efficiency. Guidelines:</p>
     * <ul>
     * <li><p>Provide the use scenario of your launched business.</p>
     * </li>
     * <li><p>Provide real-scenario SMS examples that reflect your business scenario.</p>
     * </li>
     * <li><p>Provide the content of variable parameters and describe the business scenario and the reason for selecting the variable attribute in detail.</p>
     * </li>
     * <li><p>Provide the website link of your actual business, filed domain name address, or app marketplace download link.</p>
     * </li>
     * <li><p>For logon scenarios, provide a test account and password.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>The current SMS signature is used for Double 11 promotional marketing.</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The list of signature files.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("SignFileList")
    public java.util.List<AddSmsSignRequestSignFileList> signFileList;

    /**
     * <p>The signature name. The signature name must comply with the <a href="~~108076#section-0p8-qn8-mmy~~">signature specifications</a>.</p>
     * <blockquote>
     * <ul>
     * <li>Signature names are case-insensitive. For example, <strong>Aliyun Communication</strong> and <strong>aliyun communication</strong> are considered the same name.</li>
     * <li>If your verification code signature and general-purpose signature have the same name, the system uses the general-purpose signature to send messages by default.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>China Chinese Chinese.</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The source of the signature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: the full name or abbreviation of an enterprise or public institution.</li>
     * <li><strong>1</strong>: the full name or abbreviation of a website that has an Chinese Chinese Chinese Chinese filing.</li>
     * <li><strong>2</strong>: the full name or abbreviation of an app.</li>
     * <li><strong>3</strong>: the full name or abbreviation of an official account or mini program.</li>
     * <li><strong>4</strong>: the full name or abbreviation of an e-commerce store.</li>
     * <li><strong>5</strong>: the full name or abbreviation of a trademark.</li>
     * </ul>
     * <p>For more information about signature sources, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/signature-specifications-1#section-xup-k46-yi4">Signature sources</a>.</p>
     * <blockquote>
     * <p>This operation does not support applying for signatures whose source is <strong>Testing or Learning</strong> or <strong>Online Trial</strong>. To apply for signatures with these sources, go to the <a href="https://dysms.console.aliyun.com/domestic/text/sign/add/qualification">China Chinese Chinese console</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SignSource")
    public Integer signSource;

    /**
     * <p>The type of the signature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: verification code</li>
     * <li><strong>1</strong>: general-purpose</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SignType")
    public Integer signType;

    public static AddSmsSignRequest build(java.util.Map<String, ?> map) throws Exception {
        AddSmsSignRequest self = new AddSmsSignRequest();
        return TeaModel.build(map, self);
    }

    public AddSmsSignRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddSmsSignRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public AddSmsSignRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddSmsSignRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AddSmsSignRequest setSignFileList(java.util.List<AddSmsSignRequestSignFileList> signFileList) {
        this.signFileList = signFileList;
        return this;
    }
    public java.util.List<AddSmsSignRequestSignFileList> getSignFileList() {
        return this.signFileList;
    }

    public AddSmsSignRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public AddSmsSignRequest setSignSource(Integer signSource) {
        this.signSource = signSource;
        return this;
    }
    public Integer getSignSource() {
        return this.signSource;
    }

    public AddSmsSignRequest setSignType(Integer signType) {
        this.signType = signType;
        return this;
    }
    public Integer getSignType() {
        return this.signType;
    }

    public static class AddSmsSignRequestSignFileList extends TeaModel {
        /**
         * <p>The Base64-encoded string of the qualification certificate file for the signature. The image cannot exceed 2 MB. In some scenarios, you must upload a certificate file when applying for a signature.</p>
         * <p>For more information, see <a href="https://help.aliyun.com/document_detail/463316.html">File upload specifications</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>R0lGODlhHAAmAKIHAKqqqsvLy0hISObm5vf394uL****</p>
         */
        @NameInMap("FileContents")
        public String fileContents;

        /**
         * <p>The format of the certificate file for the signature. You can upload multiple images. Supported plaintext formats are JPG, PNG, GIF, and JPEG. In some scenarios, you must upload a certificate file when applying for a signature.</p>
         * <blockquote>
         * <p>If the signature is used by others or the signature source of a user who has completed verify your identity - Individual account is an enterprise or public institution name, you must also upload a certificate file and a delegate authorization letter. For details, see <a href="https://help.aliyun.com/document_detail/108076.html">Certificate files</a> and <a href="https://help.aliyun.com/document_detail/56741.html">Letter of authorization</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>jpg</p>
         */
        @NameInMap("FileSuffix")
        public String fileSuffix;

        public static AddSmsSignRequestSignFileList build(java.util.Map<String, ?> map) throws Exception {
            AddSmsSignRequestSignFileList self = new AddSmsSignRequestSignFileList();
            return TeaModel.build(map, self);
        }

        public AddSmsSignRequestSignFileList setFileContents(String fileContents) {
            this.fileContents = fileContents;
            return this;
        }
        public String getFileContents() {
            return this.fileContents;
        }

        public AddSmsSignRequestSignFileList setFileSuffix(String fileSuffix) {
            this.fileSuffix = fileSuffix;
            return this;
        }
        public String getFileSuffix() {
            return this.fileSuffix;
        }

    }

}
