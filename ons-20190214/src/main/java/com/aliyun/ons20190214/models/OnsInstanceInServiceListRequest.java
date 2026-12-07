// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsInstanceInServiceListRequest extends TeaModel {
    /**
     * <p>Specifies whether to return resource statistics information, including the number of topics and the number of consumer groups in the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("NeedResourceInfo")
    public Boolean needResourceInfo;

    /**
     * <p>The list of tags bound to the instances. The list can contain a maximum of 20 elements.</p>
     */
    @NameInMap("Tag")
    public java.util.List<OnsInstanceInServiceListRequestTag> tag;

    public static OnsInstanceInServiceListRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsInstanceInServiceListRequest self = new OnsInstanceInServiceListRequest();
        return TeaModel.build(map, self);
    }

    public OnsInstanceInServiceListRequest setNeedResourceInfo(Boolean needResourceInfo) {
        this.needResourceInfo = needResourceInfo;
        return this;
    }
    public Boolean getNeedResourceInfo() {
        return this.needResourceInfo;
    }

    public OnsInstanceInServiceListRequest setTag(java.util.List<OnsInstanceInServiceListRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<OnsInstanceInServiceListRequestTag> getTag() {
        return this.tag;
    }

    public static class OnsInstanceInServiceListRequestTag extends TeaModel {
        /**
         * <p>The tag key of the instance. <strong>Key</strong> and <strong>Value</strong> must be both specified or both left empty. If both are specified, instances are filtered based on the tag. If neither is specified, all instances are queried.</p>
         * <ul>
         * <li>If this value is specified, it cannot be an empty string.</li>
         * <li>The value can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CartService</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the resource. <strong>Key</strong> and <strong>Value</strong> must be both specified or both left empty. If both are specified, instances are filtered based on the tag. If neither is specified, all instances are queried.</p>
         * <ul>
         * <li>If this value is specified, it can be an empty string.</li>
         * <li>The value can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SericeA</p>
         */
        @NameInMap("Value")
        public String value;

        public static OnsInstanceInServiceListRequestTag build(java.util.Map<String, ?> map) throws Exception {
            OnsInstanceInServiceListRequestTag self = new OnsInstanceInServiceListRequestTag();
            return TeaModel.build(map, self);
        }

        public OnsInstanceInServiceListRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public OnsInstanceInServiceListRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
