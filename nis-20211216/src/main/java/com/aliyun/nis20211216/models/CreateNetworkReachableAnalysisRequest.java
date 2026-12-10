// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class CreateNetworkReachableAnalysisRequest extends TeaModel {
    /**
     * <p>The network path ID. You can call the <a href="https://help.aliyun.com/document_detail/2366522.html">CreateNetworkPath</a> operation to obtain the network path ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>np-b2f618ceb2c84057****</p>
     */
    @NameInMap("NetworkPathId")
    public String networkPathId;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateNetworkReachableAnalysisRequestTag> tag;

    public static CreateNetworkReachableAnalysisRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNetworkReachableAnalysisRequest self = new CreateNetworkReachableAnalysisRequest();
        return TeaModel.build(map, self);
    }

    public CreateNetworkReachableAnalysisRequest setNetworkPathId(String networkPathId) {
        this.networkPathId = networkPathId;
        return this;
    }
    public String getNetworkPathId() {
        return this.networkPathId;
    }

    public CreateNetworkReachableAnalysisRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateNetworkReachableAnalysisRequest setTag(java.util.List<CreateNetworkReachableAnalysisRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateNetworkReachableAnalysisRequestTag> getTag() {
        return this.tag;
    }

    public static class CreateNetworkReachableAnalysisRequestTag extends TeaModel {
        /**
         * <p>The tag key. It can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * <p>You can add up to 20 tags in a single call.</p>
         * 
         * <strong>example:</strong>
         * <p>Team</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. It can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>. The value can be an empty string.</p>
         * <p>You can add up to 20 tag values in a single call.</p>
         * 
         * <strong>example:</strong>
         * <p>ops</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateNetworkReachableAnalysisRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateNetworkReachableAnalysisRequestTag self = new CreateNetworkReachableAnalysisRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateNetworkReachableAnalysisRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateNetworkReachableAnalysisRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
