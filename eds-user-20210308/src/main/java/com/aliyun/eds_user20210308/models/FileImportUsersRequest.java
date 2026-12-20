// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class FileImportUsersRequest extends TeaModel {
    /**
     * <p>The automatic lock time of the convenience account, in the YYYY-MM-DD HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2027-12-31 18:00:00</p>
     */
    @NameInMap("AutoLockTime")
    public String autoLockTime;

    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The object key of the user file to import in OSS.</p>
     * 
     * <strong>example:</strong>
     * <p>import_user_file_folder/1234567890123456/00000000-0000-4000-8000-000000000001_example-users.xlsx</p>
     */
    @NameInMap("FilePath")
    public String filePath;

    /**
     * <p>Specifies whether to set the imported account as the local administrator of the cloud desktop.</p>
     */
    @NameInMap("IsLocalAdmin")
    public Boolean isLocalAdmin;

    /**
     * <p>The activation type of the convenience account to import.</p>
     * 
     * <strong>example:</strong>
     * <p>Normal</p>
     */
    @NameInMap("OwnerType")
    public String ownerType;

    /**
     * <p>The password validity period of the imported account, in days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PasswordExpireDays")
    public Integer passwordExpireDays;

    public static FileImportUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        FileImportUsersRequest self = new FileImportUsersRequest();
        return TeaModel.build(map, self);
    }

    public FileImportUsersRequest setAutoLockTime(String autoLockTime) {
        this.autoLockTime = autoLockTime;
        return this;
    }
    public String getAutoLockTime() {
        return this.autoLockTime;
    }

    public FileImportUsersRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public FileImportUsersRequest setFilePath(String filePath) {
        this.filePath = filePath;
        return this;
    }
    public String getFilePath() {
        return this.filePath;
    }

    public FileImportUsersRequest setIsLocalAdmin(Boolean isLocalAdmin) {
        this.isLocalAdmin = isLocalAdmin;
        return this;
    }
    public Boolean getIsLocalAdmin() {
        return this.isLocalAdmin;
    }

    public FileImportUsersRequest setOwnerType(String ownerType) {
        this.ownerType = ownerType;
        return this;
    }
    public String getOwnerType() {
        return this.ownerType;
    }

    public FileImportUsersRequest setPasswordExpireDays(Integer passwordExpireDays) {
        this.passwordExpireDays = passwordExpireDays;
        return this;
    }
    public Integer getPasswordExpireDays() {
        return this.passwordExpireDays;
    }

}
