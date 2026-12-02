// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class ModifySmsSignRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The description of the SMS signature application. The description cannot exceed 200 characters in length.</p>
     * <p>This description provides reference information for the signature review. A comprehensive application description helps reviewers understand your business scenarios and improves review efficiency. Guidelines:</p>
     * <ul>
     * <li>You can provide the usage scenarios of your launched business.</li>
     * <li>You can provide SMS message examples in real scenarios to demonstrate your business scenarios.</li>
     * <li>You can provide the parameter values of variables to describe the business usage scenarios in detail and explain the reasons for choosing the variable attributes.</li>
     * <li>You can provide the website URL of your actual business, the filed domain name address, the download URL in the app marketplace, and more.</li>
     * <li>For logon scenarios, you can provide a test account and password.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>The current SMS signature is used for Double 11 shopping festival promotion and marketing</p>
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
    public java.util.List<ModifySmsSignRequestSignFileList> signFileList;

    /**
     * <p>The name of the signature.</p>
     * <blockquote>
     * <p>You can modify approved signatures, but you cannot modify the signature name. A modified signature must pass the review again before it can be used. Before the review of the modified signature is complete, the original signature cannot be used normally.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The source of the signature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: the full name or abbreviation of an enterprise or institution</li>
     * <li><strong>1</strong>: the full name or abbreviation of a website that has an ICP filing from the MIIT</li>
     * <li><strong>2</strong>: the full name or abbreviation of an app</li>
     * <li><strong>3</strong>: the full name or abbreviation of a WeChat official account or mini program</li>
     * <li><strong>4</strong>: the full name or abbreviation of an e-commerce platform store name</li>
     * <li><strong>5</strong>: the full name or abbreviation of a trademark name</li>
     * </ul>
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
     * <li><p><strong>0</strong>: verification code</p>
     * </li>
     * <li><p><strong>1</strong>: general</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SignType")
    public Integer signType;

    public static ModifySmsSignRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySmsSignRequest self = new ModifySmsSignRequest();
        return TeaModel.build(map, self);
    }

    public ModifySmsSignRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifySmsSignRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public ModifySmsSignRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifySmsSignRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifySmsSignRequest setSignFileList(java.util.List<ModifySmsSignRequestSignFileList> signFileList) {
        this.signFileList = signFileList;
        return this;
    }
    public java.util.List<ModifySmsSignRequestSignFileList> getSignFileList() {
        return this.signFileList;
    }

    public ModifySmsSignRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public ModifySmsSignRequest setSignSource(Integer signSource) {
        this.signSource = signSource;
        return this;
    }
    public Integer getSignSource() {
        return this.signSource;
    }

    public ModifySmsSignRequest setSignType(Integer signType) {
        this.signType = signType;
        return this;
    }
    public Integer getSignType() {
        return this.signType;
    }

    public static class ModifySmsSignRequestSignFileList extends TeaModel {
        /**
         * <p>The string of character data obtained after Base64 encoding of the plaintext certificate file for the signature. The image size cannot exceed 2 MB.</p>
         * <p>In some scenarios, you must upload a certificate file when you apply for a signature. For more information, see <a href="https://help.aliyun.com/document_detail/108076.html">SMS signature specifications</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>R0lGODlhHAAmAKIHAKqqqsvLy0hISObm5vf394uLiwAA</p>
         */
        @NameInMap("FileContents")
        public String fileContents;

        /**
         * <p>The format of the supporting documents for the signature. You can upload multiple images. Supported image formats include JPG, PNG, GIF, and JPEG.</p>
         * <p>In some scenarios, you must upload supporting documents when applying for a signature. For more information, see <a href="https://help.aliyun.com/document_detail/108076.html">SMS signature specifications</a>.</p>
         * <blockquote>
         * <p>If the signature is intended for use by third parties, or if the source of a signature for personal use by an individually authenticated user is an enterprise or institution name, you must also upload supporting documents and a letter of authorization. For more information, see <a href="https://help.aliyun.com/document_detail/108076.html">Supporting documents</a> and <a href="https://help.aliyun.com/document_detail/56741.html">Letter of authorization</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>jpg</p>
         */
        @NameInMap("FileSuffix")
        public String fileSuffix;

        public static ModifySmsSignRequestSignFileList build(java.util.Map<String, ?> map) throws Exception {
            ModifySmsSignRequestSignFileList self = new ModifySmsSignRequestSignFileList();
            return TeaModel.build(map, self);
        }

        public ModifySmsSignRequestSignFileList setFileContents(String fileContents) {
            this.fileContents = fileContents;
            return this;
        }
        public String getFileContents() {
            return this.fileContents;
        }

        public ModifySmsSignRequestSignFileList setFileSuffix(String fileSuffix) {
            this.fileSuffix = fileSuffix;
            return this;
        }
        public String getFileSuffix() {
            return this.fileSuffix;
        }

    }

}
