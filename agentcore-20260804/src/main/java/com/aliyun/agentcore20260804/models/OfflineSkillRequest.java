// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class OfflineSkillRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public OfflineSkillRequestBody body;

    public static OfflineSkillRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineSkillRequest self = new OfflineSkillRequest();
        return TeaModel.build(map, self);
    }

    public OfflineSkillRequest setBody(OfflineSkillRequestBody body) {
        this.body = body;
        return this;
    }
    public OfflineSkillRequestBody getBody() {
        return this.body;
    }

    public static class OfflineSkillRequestBody extends TeaModel {
        /**
         * <p>Specifies whether to ignore associated agents and agent templates and forcibly take the skill offline.</p>
         */
        @NameInMap("force")
        public Boolean force;

        /**
         * <p>The operation scope. Valid values: skill (the entire skill) and version (a specified version).</p>
         * 
         * <strong>example:</strong>
         * <p>version</p>
         */
        @NameInMap("scope")
        public String scope;

        /**
         * <p>The skill version number.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0.1</p>
         */
        @NameInMap("skillVersion")
        public String skillVersion;

        public static OfflineSkillRequestBody build(java.util.Map<String, ?> map) throws Exception {
            OfflineSkillRequestBody self = new OfflineSkillRequestBody();
            return TeaModel.build(map, self);
        }

        public OfflineSkillRequestBody setForce(Boolean force) {
            this.force = force;
            return this;
        }
        public Boolean getForce() {
            return this.force;
        }

        public OfflineSkillRequestBody setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public OfflineSkillRequestBody setSkillVersion(String skillVersion) {
            this.skillVersion = skillVersion;
            return this;
        }
        public String getSkillVersion() {
            return this.skillVersion;
        }

    }

}
