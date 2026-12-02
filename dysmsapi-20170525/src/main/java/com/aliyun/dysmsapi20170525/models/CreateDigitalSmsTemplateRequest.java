// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateDigitalSmsTemplateRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The application description for the SMS template. Describe your business scenarios in the description.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Required for *** business</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The signature.</p>
     * 
     * <strong>example:</strong>
     * <p>Signature</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The content array of the SMS template.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TemplateContents")
    public java.util.List<CreateDigitalSmsTemplateRequestTemplateContents> templateContents;

    /**
     * <p>The name of the template. The name cannot exceed 20 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>****Template</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static CreateDigitalSmsTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDigitalSmsTemplateRequest self = new CreateDigitalSmsTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateDigitalSmsTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDigitalSmsTemplateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateDigitalSmsTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateDigitalSmsTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateDigitalSmsTemplateRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public CreateDigitalSmsTemplateRequest setTemplateContents(java.util.List<CreateDigitalSmsTemplateRequestTemplateContents> templateContents) {
        this.templateContents = templateContents;
        return this;
    }
    public java.util.List<CreateDigitalSmsTemplateRequestTemplateContents> getTemplateContents() {
        return this.templateContents;
    }

    public CreateDigitalSmsTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public static class CreateDigitalSmsTemplateRequestTemplateContents extends TeaModel {
        /**
         * <p>The Base64-encoded content of the file. Convert the binary array of the file to Base64 by using the UTF-8 encoding format.</p>
         * 
         * <strong>example:</strong>
         * <p>String</p>
         */
        @NameInMap("FileContents")
        public String fileContents;

        /**
         * <p>The name of the file. Do not include the file name extension.</p>
         * 
         * <strong>example:</strong>
         * <p>file-1</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The size of the file. Unit: bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>1840901</p>
         */
        @NameInMap("FileSize")
        public Integer fileSize;

        /**
         * <p>The file name extension. Text content must be in TXT format. Images support GIF, JPG, and PNG formats. Audio files support the MP3 format. Video files support the MP4 format. Only one video file can be uploaded.</p>
         * 
         * <strong>example:</strong>
         * <p>txt</p>
         */
        @NameInMap("FileSuffix")
        public String fileSuffix;

        public static CreateDigitalSmsTemplateRequestTemplateContents build(java.util.Map<String, ?> map) throws Exception {
            CreateDigitalSmsTemplateRequestTemplateContents self = new CreateDigitalSmsTemplateRequestTemplateContents();
            return TeaModel.build(map, self);
        }

        public CreateDigitalSmsTemplateRequestTemplateContents setFileContents(String fileContents) {
            this.fileContents = fileContents;
            return this;
        }
        public String getFileContents() {
            return this.fileContents;
        }

        public CreateDigitalSmsTemplateRequestTemplateContents setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CreateDigitalSmsTemplateRequestTemplateContents setFileSize(Integer fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Integer getFileSize() {
            return this.fileSize;
        }

        public CreateDigitalSmsTemplateRequestTemplateContents setFileSuffix(String fileSuffix) {
            this.fileSuffix = fileSuffix;
            return this;
        }
        public String getFileSuffix() {
            return this.fileSuffix;
        }

    }

}
