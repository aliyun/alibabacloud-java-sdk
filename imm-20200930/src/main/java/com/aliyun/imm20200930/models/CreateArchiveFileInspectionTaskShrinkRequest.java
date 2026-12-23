// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class CreateArchiveFileInspectionTaskShrinkRequest extends TeaModel {
    /**
     * <p><strong>Leave this parameter empty unless otherwise required.</strong></p>
     * <p>The chain authorization configuration. This parameter is optional. For more information, see <a href="https://help.aliyun.com/document_detail/465340.html">Use chain authorization to access resources of other entities</a>.</p>
     */
    @NameInMap("CredentialConfig")
    public String credentialConfigShrink;

    /**
     * <p>The message notification configuration. For details, click Notification. For the format of asynchronous notification messages, see <a href="https://help.aliyun.com/document_detail/2743997.html">Asynchronous notification message format</a>.</p>
     * <blockquote>
     * <p>Currently, Intelligent Media Management does not support specifying a callback URL for API call callbacks. Use MNS.</p>
     * </blockquote>
     */
    @NameInMap("Notification")
    public String notificationShrink;

    /**
     * <p>The password to compress the file. If the file is encrypted and compressed, you must provide the password to view the information in the compressed file.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("Password")
    public String password;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/478153.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The storage location of the archive.</p>
     * <p>The OSS address format is oss://${Bucket}/${Object}, where <code>${Bucket}</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>${Object}</code> is the full path of compressed file, including compressed file name extension.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://bucket/test-object.zip</p>
     */
    @NameInMap("SourceURI")
    public String sourceURI;

    /**
     * <p>The custom user data. This data is returned in asynchronous message notifications to help you associate and process the notifications in your system. The maximum length is 2,048 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>test-data</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static CreateArchiveFileInspectionTaskShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateArchiveFileInspectionTaskShrinkRequest self = new CreateArchiveFileInspectionTaskShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setCredentialConfigShrink(String credentialConfigShrink) {
        this.credentialConfigShrink = credentialConfigShrink;
        return this;
    }
    public String getCredentialConfigShrink() {
        return this.credentialConfigShrink;
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setNotificationShrink(String notificationShrink) {
        this.notificationShrink = notificationShrink;
        return this;
    }
    public String getNotificationShrink() {
        return this.notificationShrink;
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setPassword(String password) {
        this.password = password;
        return this;
    }
    public String getPassword() {
        return this.password;
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setSourceURI(String sourceURI) {
        this.sourceURI = sourceURI;
        return this;
    }
    public String getSourceURI() {
        return this.sourceURI;
    }

    public CreateArchiveFileInspectionTaskShrinkRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
