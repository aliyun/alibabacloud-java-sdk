// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class GetMediaConnectFlowInputResponseBody extends TeaModel {
    /**
     * <p>The response body.</p>
     */
    @NameInMap("Content")
    public GetMediaConnectFlowInputResponseBodyContent content;

    /**
     * <p>The description of the API call.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D4C231DF-103A-55FF-8D09-E699552457DE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The returned error code. A value of 0 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RetCode")
    public Integer retCode;

    public static GetMediaConnectFlowInputResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMediaConnectFlowInputResponseBody self = new GetMediaConnectFlowInputResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMediaConnectFlowInputResponseBody setContent(GetMediaConnectFlowInputResponseBodyContent content) {
        this.content = content;
        return this;
    }
    public GetMediaConnectFlowInputResponseBodyContent getContent() {
        return this.content;
    }

    public GetMediaConnectFlowInputResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetMediaConnectFlowInputResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMediaConnectFlowInputResponseBody setRetCode(Integer retCode) {
        this.retCode = retCode;
        return this;
    }
    public Integer getRetCode() {
        return this.retCode;
    }

    public static class GetMediaConnectFlowInputResponseBodyContent extends TeaModel {
        /**
         * <p>The IP address whitelist of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>10.211.0.0/17</p>
         */
        @NameInMap("BackupCidrs")
        public String backupCidrs;

        /**
         * <p>The time when the backup input was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-18T01:29:24Z</p>
         */
        @NameInMap("BackupCreateTime")
        public String backupCreateTime;

        /**
         * <p>The internal IP address for pushing the backup stream. This parameter is valid only when cloud access is established through an Express Connect circuit.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        @NameInMap("BackupInnerInputUrl")
        public String backupInnerInputUrl;

        /**
         * <p>The name of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>AliTestInput-sub</p>
         */
        @NameInMap("BackupInputName")
        public String backupInputName;

        /**
         * <p>The status of the backup input, which indicates whether the backup stream is being pushed.</p>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("BackupInputStatus")
        public String backupInputStatus;

        /**
         * <p>The URL of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>rtmp://1.2.3.4:1935/live/AliTestInput_8666ec062190f00e263012666319a5be_backup</p>
         */
        @NameInMap("BackupInputUrl")
        public String backupInputUrl;

        /**
         * <p>The maximum bitrate of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000</p>
         */
        @NameInMap("BackupMaxBitrate")
        public Integer backupMaxBitrate;

        /**
         * <p>The SRT latency of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("BackupSrtLatency")
        public Integer backupSrtLatency;

        /**
         * <p>The SRT encryption passphrase of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>FICUBPX4Q77DYHRF</p>
         */
        @NameInMap("BackupSrtPassphrase")
        public String backupSrtPassphrase;

        /**
         * <p>The SRT encryption key length of the backup input.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("BackupSrtPbkeyLen")
        public Integer backupSrtPbkeyLen;

        /**
         * <p>The IP address whitelist in CIDR format. Multiple CIDR blocks are separated by commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>10.211.0.0/17</p>
         */
        @NameInMap("Cidrs")
        public String cidrs;

        /**
         * <p>The time when the input was created. The time is displayed in UTC and formatted in accordance with ISO 8601, ending with Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-07-18T01:29:24Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The internal IP address for stream pushing. This parameter is valid only when cloud access is established through an Express Connect circuit.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        @NameInMap("InnerInputUrl")
        public String innerInputUrl;

        /**
         * <p>The name of the input.</p>
         * 
         * <strong>example:</strong>
         * <p>AliTestInput</p>
         */
        @NameInMap("InputName")
        public String inputName;

        /**
         * <p>The input type.</p>
         * 
         * <strong>example:</strong>
         * <p>RTMP-PUSH</p>
         */
        @NameInMap("InputProtocol")
        public String inputProtocol;

        /**
         * <p>The input status, which indicates whether the primary stream is being pushed.</p>
         * 
         * <strong>example:</strong>
         * <p>online</p>
         */
        @NameInMap("InputStatus")
        public String inputStatus;

        /**
         * <p>The URL of the input.</p>
         * 
         * <strong>example:</strong>
         * <p>rtmp://1.2.3.4:1935/live/AliTestInput_8666ec062190f00e263012666319a5be</p>
         */
        @NameInMap("InputUrl")
        public String inputUrl;

        /**
         * <p>The maximum bitrate of the input, in bps.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000</p>
         */
        @NameInMap("MaxBitrate")
        public Integer maxBitrate;

        /**
         * <p>The instance ID of the peer flow. This parameter is required when the output type is Flow.</p>
         * 
         * <strong>example:</strong>
         * <p>05c3adf4-aa0e-421d-a991-48ceae3e642e</p>
         */
        @NameInMap("PairFlowId")
        public String pairFlowId;

        /**
         * <p>The output name of the peer flow. This parameter is required only when the input type is Flow.</p>
         * 
         * <strong>example:</strong>
         * <p>AliTestOutput</p>
         */
        @NameInMap("PairOutputName")
        public String pairOutputName;

        /**
         * <p>The SRT latency, in milliseconds. This parameter is required only when the input type is SRT-Listener or SRT-Caller.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("SrtLatency")
        public Integer srtLatency;

        /**
         * <p>The SRT encryption passphrase. This parameter is required only when the input type is SRT-Listener or SRT-Caller.</p>
         * 
         * <strong>example:</strong>
         * <p>FICUBPX4Q77DYHRF</p>
         */
        @NameInMap("SrtPassphrase")
        public String srtPassphrase;

        /**
         * <p>The SRT encryption key length. This parameter is required only when the input type is SRT-Listener or SRT-Caller.</p>
         * 
         * <strong>example:</strong>
         * <p>32</p>
         */
        @NameInMap("SrtPbkeyLen")
        public Integer srtPbkeyLen;

        public static GetMediaConnectFlowInputResponseBodyContent build(java.util.Map<String, ?> map) throws Exception {
            GetMediaConnectFlowInputResponseBodyContent self = new GetMediaConnectFlowInputResponseBodyContent();
            return TeaModel.build(map, self);
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupCidrs(String backupCidrs) {
            this.backupCidrs = backupCidrs;
            return this;
        }
        public String getBackupCidrs() {
            return this.backupCidrs;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupCreateTime(String backupCreateTime) {
            this.backupCreateTime = backupCreateTime;
            return this;
        }
        public String getBackupCreateTime() {
            return this.backupCreateTime;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupInnerInputUrl(String backupInnerInputUrl) {
            this.backupInnerInputUrl = backupInnerInputUrl;
            return this;
        }
        public String getBackupInnerInputUrl() {
            return this.backupInnerInputUrl;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupInputName(String backupInputName) {
            this.backupInputName = backupInputName;
            return this;
        }
        public String getBackupInputName() {
            return this.backupInputName;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupInputStatus(String backupInputStatus) {
            this.backupInputStatus = backupInputStatus;
            return this;
        }
        public String getBackupInputStatus() {
            return this.backupInputStatus;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupInputUrl(String backupInputUrl) {
            this.backupInputUrl = backupInputUrl;
            return this;
        }
        public String getBackupInputUrl() {
            return this.backupInputUrl;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupMaxBitrate(Integer backupMaxBitrate) {
            this.backupMaxBitrate = backupMaxBitrate;
            return this;
        }
        public Integer getBackupMaxBitrate() {
            return this.backupMaxBitrate;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupSrtLatency(Integer backupSrtLatency) {
            this.backupSrtLatency = backupSrtLatency;
            return this;
        }
        public Integer getBackupSrtLatency() {
            return this.backupSrtLatency;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupSrtPassphrase(String backupSrtPassphrase) {
            this.backupSrtPassphrase = backupSrtPassphrase;
            return this;
        }
        public String getBackupSrtPassphrase() {
            return this.backupSrtPassphrase;
        }

        public GetMediaConnectFlowInputResponseBodyContent setBackupSrtPbkeyLen(Integer backupSrtPbkeyLen) {
            this.backupSrtPbkeyLen = backupSrtPbkeyLen;
            return this;
        }
        public Integer getBackupSrtPbkeyLen() {
            return this.backupSrtPbkeyLen;
        }

        public GetMediaConnectFlowInputResponseBodyContent setCidrs(String cidrs) {
            this.cidrs = cidrs;
            return this;
        }
        public String getCidrs() {
            return this.cidrs;
        }

        public GetMediaConnectFlowInputResponseBodyContent setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public GetMediaConnectFlowInputResponseBodyContent setInnerInputUrl(String innerInputUrl) {
            this.innerInputUrl = innerInputUrl;
            return this;
        }
        public String getInnerInputUrl() {
            return this.innerInputUrl;
        }

        public GetMediaConnectFlowInputResponseBodyContent setInputName(String inputName) {
            this.inputName = inputName;
            return this;
        }
        public String getInputName() {
            return this.inputName;
        }

        public GetMediaConnectFlowInputResponseBodyContent setInputProtocol(String inputProtocol) {
            this.inputProtocol = inputProtocol;
            return this;
        }
        public String getInputProtocol() {
            return this.inputProtocol;
        }

        public GetMediaConnectFlowInputResponseBodyContent setInputStatus(String inputStatus) {
            this.inputStatus = inputStatus;
            return this;
        }
        public String getInputStatus() {
            return this.inputStatus;
        }

        public GetMediaConnectFlowInputResponseBodyContent setInputUrl(String inputUrl) {
            this.inputUrl = inputUrl;
            return this;
        }
        public String getInputUrl() {
            return this.inputUrl;
        }

        public GetMediaConnectFlowInputResponseBodyContent setMaxBitrate(Integer maxBitrate) {
            this.maxBitrate = maxBitrate;
            return this;
        }
        public Integer getMaxBitrate() {
            return this.maxBitrate;
        }

        public GetMediaConnectFlowInputResponseBodyContent setPairFlowId(String pairFlowId) {
            this.pairFlowId = pairFlowId;
            return this;
        }
        public String getPairFlowId() {
            return this.pairFlowId;
        }

        public GetMediaConnectFlowInputResponseBodyContent setPairOutputName(String pairOutputName) {
            this.pairOutputName = pairOutputName;
            return this;
        }
        public String getPairOutputName() {
            return this.pairOutputName;
        }

        public GetMediaConnectFlowInputResponseBodyContent setSrtLatency(Integer srtLatency) {
            this.srtLatency = srtLatency;
            return this;
        }
        public Integer getSrtLatency() {
            return this.srtLatency;
        }

        public GetMediaConnectFlowInputResponseBodyContent setSrtPassphrase(String srtPassphrase) {
            this.srtPassphrase = srtPassphrase;
            return this;
        }
        public String getSrtPassphrase() {
            return this.srtPassphrase;
        }

        public GetMediaConnectFlowInputResponseBodyContent setSrtPbkeyLen(Integer srtPbkeyLen) {
            this.srtPbkeyLen = srtPbkeyLen;
            return this;
        }
        public Integer getSrtPbkeyLen() {
            return this.srtPbkeyLen;
        }

    }

}
