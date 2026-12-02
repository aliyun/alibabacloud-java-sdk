// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ReflectEntityPortraitResponseBody extends TeaModel {
    /**
     * <p>The inference answer.</p>
     * 
     * <strong>example:</strong>
     * <p>The node pool uses pay-as-you-go elastic nodes</p>
     */
    @NameInMap("answer")
    public String answer;

    /**
     * <p>The evidence cited in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;memoryIds&quot;:[&quot;mem_01&quot;],&quot;mentalModelIds&quot;:[&quot;infrastructure&quot;],&quot;directiveNames&quot;:[]}</p>
     */
    @NameInMap("citations")
    public ReflectEntityPortraitResponseBodyCitations citations;

    /**
     * <p>The structured output parsed according to the JSON Schema. This value is null if no structured output is available.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;summary&quot;:&quot;节点池使用按量付费弹性节点。&quot;}</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("structuredOutput")
    public java.util.Map<String, ?> structuredOutput;

    /**
     * <p>Indicates whether the response lacks supporting evidence.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ungroundedWarning")
    public Boolean ungroundedWarning;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cn-beijing</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ReflectEntityPortraitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ReflectEntityPortraitResponseBody self = new ReflectEntityPortraitResponseBody();
        return TeaModel.build(map, self);
    }

    public ReflectEntityPortraitResponseBody setAnswer(String answer) {
        this.answer = answer;
        return this;
    }
    public String getAnswer() {
        return this.answer;
    }

    public ReflectEntityPortraitResponseBody setCitations(ReflectEntityPortraitResponseBodyCitations citations) {
        this.citations = citations;
        return this;
    }
    public ReflectEntityPortraitResponseBodyCitations getCitations() {
        return this.citations;
    }

    public ReflectEntityPortraitResponseBody setStructuredOutput(java.util.Map<String, ?> structuredOutput) {
        this.structuredOutput = structuredOutput;
        return this;
    }
    public java.util.Map<String, ?> getStructuredOutput() {
        return this.structuredOutput;
    }

    public ReflectEntityPortraitResponseBody setUngroundedWarning(Boolean ungroundedWarning) {
        this.ungroundedWarning = ungroundedWarning;
        return this;
    }
    public Boolean getUngroundedWarning() {
        return this.ungroundedWarning;
    }

    public ReflectEntityPortraitResponseBody setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class ReflectEntityPortraitResponseBodyCitations extends TeaModel {
        /**
         * <p>The instructions cited in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;prefer-spot&quot;]</p>
         */
        @NameInMap("directiveNames")
        public java.util.List<String> directiveNames;

        /**
         * <p>The IDs of the cited facts.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;mem_01&quot;]</p>
         */
        @NameInMap("memoryIds")
        public java.util.List<String> memoryIds;

        /**
         * <p>The IDs of the cited portraits.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;infrastructure&quot;]</p>
         */
        @NameInMap("mentalModelIds")
        public java.util.List<String> mentalModelIds;

        public static ReflectEntityPortraitResponseBodyCitations build(java.util.Map<String, ?> map) throws Exception {
            ReflectEntityPortraitResponseBodyCitations self = new ReflectEntityPortraitResponseBodyCitations();
            return TeaModel.build(map, self);
        }

        public ReflectEntityPortraitResponseBodyCitations setDirectiveNames(java.util.List<String> directiveNames) {
            this.directiveNames = directiveNames;
            return this;
        }
        public java.util.List<String> getDirectiveNames() {
            return this.directiveNames;
        }

        public ReflectEntityPortraitResponseBodyCitations setMemoryIds(java.util.List<String> memoryIds) {
            this.memoryIds = memoryIds;
            return this;
        }
        public java.util.List<String> getMemoryIds() {
            return this.memoryIds;
        }

        public ReflectEntityPortraitResponseBodyCitations setMentalModelIds(java.util.List<String> mentalModelIds) {
            this.mentalModelIds = mentalModelIds;
            return this;
        }
        public java.util.List<String> getMentalModelIds() {
            return this.mentalModelIds;
        }

    }

}
