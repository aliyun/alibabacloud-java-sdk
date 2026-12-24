// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeNotificationTargetsResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>81A7C20D-CED4-2B35-A518-6D7E92407483</p>
     */
    @NameInMap("requestId")
    public String requestId;

    @NameInMap("targets")
    public java.util.List<DescribeNotificationTargetsResponseBodyTargets> targets;

    /**
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static DescribeNotificationTargetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeNotificationTargetsResponseBody self = new DescribeNotificationTargetsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeNotificationTargetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeNotificationTargetsResponseBody setTargets(java.util.List<DescribeNotificationTargetsResponseBodyTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<DescribeNotificationTargetsResponseBodyTargets> getTargets() {
        return this.targets;
    }

    public DescribeNotificationTargetsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeNotificationTargetsResponseBodyTargetsChannels extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p><a href="mailto:ops@example.com">ops@example.com</a></p>
         */
        @NameInMap("address")
        public String address;

        /**
         * <strong>example:</strong>
         * <p>EMAIL</p>
         */
        @NameInMap("channelType")
        public String channelType;

        @NameInMap("verified")
        public Boolean verified;

        public static DescribeNotificationTargetsResponseBodyTargetsChannels build(java.util.Map<String, ?> map) throws Exception {
            DescribeNotificationTargetsResponseBodyTargetsChannels self = new DescribeNotificationTargetsResponseBodyTargetsChannels();
            return TeaModel.build(map, self);
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public DescribeNotificationTargetsResponseBodyTargetsChannels setVerified(Boolean verified) {
            this.verified = verified;
            return this;
        }
        public Boolean getVerified() {
            return this.verified;
        }

    }

    public static class DescribeNotificationTargetsResponseBodyTargets extends TeaModel {
        @NameInMap("channels")
        public java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> channels;

        /**
         * <strong>example:</strong>
         * <p>opscontact</p>
         */
        @NameInMap("identifier")
        public String identifier;

        /**
         * <strong>example:</strong>
         * <p>运维值班</p>
         */
        @NameInMap("name")
        public String name;

        public static DescribeNotificationTargetsResponseBodyTargets build(java.util.Map<String, ?> map) throws Exception {
            DescribeNotificationTargetsResponseBodyTargets self = new DescribeNotificationTargetsResponseBodyTargets();
            return TeaModel.build(map, self);
        }

        public DescribeNotificationTargetsResponseBodyTargets setChannels(java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> channels) {
            this.channels = channels;
            return this;
        }
        public java.util.List<DescribeNotificationTargetsResponseBodyTargetsChannels> getChannels() {
            return this.channels;
        }

        public DescribeNotificationTargetsResponseBodyTargets setIdentifier(String identifier) {
            this.identifier = identifier;
            return this;
        }
        public String getIdentifier() {
            return this.identifier;
        }

        public DescribeNotificationTargetsResponseBodyTargets setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
