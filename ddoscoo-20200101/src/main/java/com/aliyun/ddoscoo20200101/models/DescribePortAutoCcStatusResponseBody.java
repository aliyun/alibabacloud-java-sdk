// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribePortAutoCcStatusResponseBody extends TeaModel {
    /**
     * <p>The configuration information of AI-based intelligent protection for non-website services.</p>
     */
    @NameInMap("PortAutoCcStatus")
    public java.util.List<DescribePortAutoCcStatusResponseBodyPortAutoCcStatus> portAutoCcStatus;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>BC3C6403-F248-4125-B2C9-8733ED94EA85</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribePortAutoCcStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribePortAutoCcStatusResponseBody self = new DescribePortAutoCcStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribePortAutoCcStatusResponseBody setPortAutoCcStatus(java.util.List<DescribePortAutoCcStatusResponseBodyPortAutoCcStatus> portAutoCcStatus) {
        this.portAutoCcStatus = portAutoCcStatus;
        return this;
    }
    public java.util.List<DescribePortAutoCcStatusResponseBodyPortAutoCcStatus> getPortAutoCcStatus() {
        return this.portAutoCcStatus;
    }

    public DescribePortAutoCcStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribePortAutoCcStatusResponseBodyPortAutoCcStatus extends TeaModel {
        /**
         * <p>The mode of AI-based intelligent protection. Valid values:</p>
         * <ul>
         * <li><strong>normal</strong>: Normal.</li>
         * <li><strong>loose</strong>: Loose.</li>
         * <li><strong>strict</strong>: Strict.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The status of the AI-based intelligent protection switch. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>on</p>
         */
        @NameInMap("Switch")
        public String _switch;

        /**
         * <p>The protection pattern for ports 80 and 443. Valid values:</p>
         * <ul>
         * <li><strong>normal</strong>: Normal.</li>
         * <li><strong>loose</strong>: Loose.</li>
         * <li><strong>strict</strong>: Strict.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>normal</p>
         */
        @NameInMap("WebMode")
        public String webMode;

        /**
         * <p>The status of the protection switch for ports 80 and 443. Valid values:</p>
         * <ul>
         * <li><strong>on</strong>: Enabled.</li>
         * <li><strong>off</strong>: Disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("WebSwitch")
        public String webSwitch;

        public static DescribePortAutoCcStatusResponseBodyPortAutoCcStatus build(java.util.Map<String, ?> map) throws Exception {
            DescribePortAutoCcStatusResponseBodyPortAutoCcStatus self = new DescribePortAutoCcStatusResponseBodyPortAutoCcStatus();
            return TeaModel.build(map, self);
        }

        public DescribePortAutoCcStatusResponseBodyPortAutoCcStatus setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public DescribePortAutoCcStatusResponseBodyPortAutoCcStatus set_switch(String _switch) {
            this._switch = _switch;
            return this;
        }
        public String get_switch() {
            return this._switch;
        }

        public DescribePortAutoCcStatusResponseBodyPortAutoCcStatus setWebMode(String webMode) {
            this.webMode = webMode;
            return this;
        }
        public String getWebMode() {
            return this.webMode;
        }

        public DescribePortAutoCcStatusResponseBodyPortAutoCcStatus setWebSwitch(String webSwitch) {
            this.webSwitch = webSwitch;
            return this;
        }
        public String getWebSwitch() {
            return this.webSwitch;
        }

    }

}
