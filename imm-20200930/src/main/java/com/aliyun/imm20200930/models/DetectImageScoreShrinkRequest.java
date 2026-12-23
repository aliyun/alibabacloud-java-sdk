// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class DetectImageScoreShrinkRequest extends TeaModel {
    /**
     * <p><strong>Leave this parameter empty unless otherwise required.</strong></p>
     * <p>The chained authorization configuration. This parameter is optional. For more information, see <a href="https://help.aliyun.com/document_detail/465340.html">Use chained authorization to access other entity resources</a>.</p>
     */
    @NameInMap("CredentialConfig")
    public String credentialConfigShrink;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://help.aliyun.com/document_detail/477051.html">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    /**
     * <p>The OSS URL of the source image.</p>
     * <p>The OSS URL format is oss://${Bucket}/${Object}, where <code>${Bucket}</code> is the name of the OSS bucket that resides in the same region as the current project, and <code>${Object}</code> is the full path of the file including the file name extension.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://examplebucket/sampleobject.jpg</p>
     */
    @NameInMap("SourceURI")
    public String sourceURI;

    public static DetectImageScoreShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DetectImageScoreShrinkRequest self = new DetectImageScoreShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DetectImageScoreShrinkRequest setCredentialConfigShrink(String credentialConfigShrink) {
        this.credentialConfigShrink = credentialConfigShrink;
        return this;
    }
    public String getCredentialConfigShrink() {
        return this.credentialConfigShrink;
    }

    public DetectImageScoreShrinkRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public DetectImageScoreShrinkRequest setSourceURI(String sourceURI) {
        this.sourceURI = sourceURI;
        return this;
    }
    public String getSourceURI() {
        return this.sourceURI;
    }

}
