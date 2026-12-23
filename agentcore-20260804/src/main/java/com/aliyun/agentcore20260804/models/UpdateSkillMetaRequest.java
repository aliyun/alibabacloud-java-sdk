// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateSkillMetaRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public UpdateSkillMetaRequestBody body;

    public static UpdateSkillMetaRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSkillMetaRequest self = new UpdateSkillMetaRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSkillMetaRequest setBody(UpdateSkillMetaRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateSkillMetaRequestBody getBody() {
        return this.body;
    }

    public static class UpdateSkillMetaRequestBody extends TeaModel {
        /**
         * <p>The display name of the skill. The name can be up to 128 Unicode characters in length and cannot contain line breaks or control characters. Pass an empty string to clear the display name. If you do not pass this parameter, the display name is not modified. You must provide at least one updatable field.</p>
         * 
         * <strong>example:</strong>
         * <p>Code Review Assistant</p>
         */
        @NameInMap("displayName")
        public String displayName;

        public static UpdateSkillMetaRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateSkillMetaRequestBody self = new UpdateSkillMetaRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateSkillMetaRequestBody setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

    }

}
