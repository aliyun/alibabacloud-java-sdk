// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadSkillViaOssRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public UploadSkillViaOssRequestBody body;

    public static UploadSkillViaOssRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadSkillViaOssRequest self = new UploadSkillViaOssRequest();
        return TeaModel.build(map, self);
    }

    public UploadSkillViaOssRequest setBody(UploadSkillViaOssRequestBody body) {
        this.body = body;
        return this;
    }
    public UploadSkillViaOssRequestBody getBody() {
        return this.body;
    }

    public static class UploadSkillViaOssRequestBody extends TeaModel {
        /**
         * <p>The commit message.</p>
         * 
         * <strong>example:</strong>
         * <p>Update documentation</p>
         */
        @NameInMap("commitMsg")
        public String commitMsg;

        /**
         * <p>The display name of the skill. This parameter is optional. The name can be up to 128 Unicode characters in length and cannot contain line breaks or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Code Review Assistant</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The name of the OSS object.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>imports/example.zip</p>
         */
        @NameInMap("ossObjectName")
        public String ossObjectName;

        /**
         * <p>Specifies whether to overwrite an existing skill. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overwrite")
        public Boolean overwrite;

        /**
         * <p>Specifies the target version for the upload. This parameter is optional and serves as a fallback when the ZIP file does not contain version information.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("targetVersion")
        public String targetVersion;

        public static UploadSkillViaOssRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UploadSkillViaOssRequestBody self = new UploadSkillViaOssRequestBody();
            return TeaModel.build(map, self);
        }

        public UploadSkillViaOssRequestBody setCommitMsg(String commitMsg) {
            this.commitMsg = commitMsg;
            return this;
        }
        public String getCommitMsg() {
            return this.commitMsg;
        }

        public UploadSkillViaOssRequestBody setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UploadSkillViaOssRequestBody setOssObjectName(String ossObjectName) {
            this.ossObjectName = ossObjectName;
            return this;
        }
        public String getOssObjectName() {
            return this.ossObjectName;
        }

        public UploadSkillViaOssRequestBody setOverwrite(Boolean overwrite) {
            this.overwrite = overwrite;
            return this;
        }
        public Boolean getOverwrite() {
            return this.overwrite;
        }

        public UploadSkillViaOssRequestBody setTargetVersion(String targetVersion) {
            this.targetVersion = targetVersion;
            return this;
        }
        public String getTargetVersion() {
            return this.targetVersion;
        }

    }

}
