// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class OSSExportConfiguration extends TeaModel {
    /**
     * <p>The start time of the time range. If the value is set to 1, the shipping starts from the first entry of data in the Logstore.</p>
     * 
     * <strong>example:</strong>
     * <p>1718380800</p>
     */
    @NameInMap("fromTime")
    public Long fromTime;

    /**
     * <p>The name of the Logstore.</p>
     * 
     * <strong>example:</strong>
     * <p>my-logstore</p>
     */
    @NameInMap("logstore")
    public String logstore;

    /**
     * <p>The ARN of the RAM role used to read Simple Log Service data. Specify the ARN of your RAM role.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890:role/aliyunlogdefaultrole</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The configuration for shipping data to OSS.</p>
     */
    @NameInMap("sink")
    public OSSExportConfigurationSink sink;

    /**
     * <p>Specifies whether to use secure transport.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("sourceSecureTransport")
    public Boolean sourceSecureTransport;

    /**
     * <p>The end time of the time range. If the value is set to 0, the task runs continuously until it is manually stopped.</p>
     * 
     * <strong>example:</strong>
     * <p>1718380800</p>
     */
    @NameInMap("toTime")
    public Long toTime;

    public static OSSExportConfiguration build(java.util.Map<String, ?> map) throws Exception {
        OSSExportConfiguration self = new OSSExportConfiguration();
        return TeaModel.build(map, self);
    }

    public OSSExportConfiguration setFromTime(Long fromTime) {
        this.fromTime = fromTime;
        return this;
    }
    public Long getFromTime() {
        return this.fromTime;
    }

    public OSSExportConfiguration setLogstore(String logstore) {
        this.logstore = logstore;
        return this;
    }
    public String getLogstore() {
        return this.logstore;
    }

    public OSSExportConfiguration setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public OSSExportConfiguration setSink(OSSExportConfigurationSink sink) {
        this.sink = sink;
        return this;
    }
    public OSSExportConfigurationSink getSink() {
        return this.sink;
    }

    public OSSExportConfiguration setSourceSecureTransport(Boolean sourceSecureTransport) {
        this.sourceSecureTransport = sourceSecureTransport;
        return this;
    }
    public Boolean getSourceSecureTransport() {
        return this.sourceSecureTransport;
    }

    public OSSExportConfiguration setToTime(Long toTime) {
        this.toTime = toTime;
        return this;
    }
    public Long getToTime() {
        return this.toTime;
    }

    public static class OSSExportConfigurationSink extends TeaModel {
        /**
         * <p>OSS Bucket</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-bucket</p>
         */
        @NameInMap("bucket")
        public String bucket;

        /**
         * <p>The shipping interval. Valid values: 300 to 900. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("bufferInterval")
        public Long bufferInterval;

        /**
         * <p>The size of the shipped object. Valid values: 5 to 256. Unit: MB.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("bufferSize")
        public Long bufferSize;

        /**
         * <p>The compression type. Four compression types are supported: snappy, gzip, zstd, and none.</p>
         * 
         * <strong>example:</strong>
         * <p>snappy</p>
         */
        @NameInMap("compressionType")
        public String compressionType;

        /**
         * <p>The content details of the OSS object. Note: The value of this parameter is in JSON format and must be updated based on the value of the contentType parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;null&quot;:&quot;-&quot;,&quot;header&quot;:false,&quot;lineFeed&quot;:&quot;\n&quot;,&quot;quote&quot;:&quot;&quot;,&quot;delimiter&quot;:&quot;,&quot;,&quot;columns&quot;:[&quot;a&quot;,&quot;b&quot;,&quot;c&quot;,&quot;d&quot;]}</p>
         */
        @NameInMap("contentDetail")
        public java.util.Map<String, ?> contentDetail;

        /**
         * <p>The storage format of the OSS object. Four formats are supported: json, parquet, csv, and orc.</p>
         * 
         * <strong>example:</strong>
         * <p>csv</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The delayed shipping time.</p>
         * <blockquote>
         * <ul>
         * <li>This field is deprecated.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("delaySec")
        @Deprecated
        public Long delaySec;

        /**
         * <p>The delayed shipping time. The specified time cannot exceed the data retention period of the destination Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>900</p>
         */
        @NameInMap("delaySeconds")
        public Long delaySeconds;

        /**
         * <p>Specifies whether to enable dynamic partitioning. This parameter takes effect only for OSS data shipping.</p>
         * 
         * <strong>example:</strong>
         * <p>service=${service}/%Y/%m/%d/%H/%M</p>
         */
        @NameInMap("enableDynamicPartition")
        public Boolean enableDynamicPartition;

        /**
         * <ul>
         * <li>The OSS endpoint. Only internal OSS endpoints in the same region are supported. For more information, see <a href="https://help.aliyun.com/document_detail/31837.html">OSS regions and endpoints</a>. The value format is <code>http://+OSS endpoint</code>.</li>
         * <li>The OSS-HDFS endpoint. Only internal OSS-HDFS endpoints in the same region are supported.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss-cn-hangzhou-internal.aliyuncs.com">https://oss-cn-hangzhou-internal.aliyuncs.com</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The directory for failed data. This parameter takes effect only for OSS data shipping.</p>
         * 
         * <strong>example:</strong>
         * <p>error/{errorType}/</p>
         */
        @NameInMap("errorOutputPrefix")
        public String errorOutputPrefix;

        /**
         * <p>The partition format. For more information, see <a href="https://help.aliyun.com/document_detail/371934.html">Partition format</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>%Y/%m/%d/%H/%M</p>
         */
        @NameInMap("pathFormat")
        public String pathFormat;

        /**
         * <p>The type of the partition format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>time</p>
         */
        @NameInMap("pathFormatType")
        public String pathFormatType;

        /**
         * <p>The prefix of the OSS object.</p>
         * 
         * <strong>example:</strong>
         * <p>prefix-demo/</p>
         */
        @NameInMap("prefix")
        public String prefix;

        /**
         * <p>The ARN of the RAM role used to write data to OSS. Specify the ARN of your RAM role.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890:role/aliyunlogdefaultrole</p>
         */
        @NameInMap("roleArn")
        public String roleArn;

        /**
         * <p>The suffix of the OSS object.</p>
         * 
         * <strong>example:</strong>
         * <p>.json</p>
         */
        @NameInMap("suffix")
        public String suffix;

        /**
         * <p>The time zone. For more information, see <a href="https://help.aliyun.com/document_detail/375323.html">Time zone list</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static OSSExportConfigurationSink build(java.util.Map<String, ?> map) throws Exception {
            OSSExportConfigurationSink self = new OSSExportConfigurationSink();
            return TeaModel.build(map, self);
        }

        public OSSExportConfigurationSink setBucket(String bucket) {
            this.bucket = bucket;
            return this;
        }
        public String getBucket() {
            return this.bucket;
        }

        public OSSExportConfigurationSink setBufferInterval(Long bufferInterval) {
            this.bufferInterval = bufferInterval;
            return this;
        }
        public Long getBufferInterval() {
            return this.bufferInterval;
        }

        public OSSExportConfigurationSink setBufferSize(Long bufferSize) {
            this.bufferSize = bufferSize;
            return this;
        }
        public Long getBufferSize() {
            return this.bufferSize;
        }

        public OSSExportConfigurationSink setCompressionType(String compressionType) {
            this.compressionType = compressionType;
            return this;
        }
        public String getCompressionType() {
            return this.compressionType;
        }

        public OSSExportConfigurationSink setContentDetail(java.util.Map<String, ?> contentDetail) {
            this.contentDetail = contentDetail;
            return this;
        }
        public java.util.Map<String, ?> getContentDetail() {
            return this.contentDetail;
        }

        public OSSExportConfigurationSink setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        @Deprecated
        public OSSExportConfigurationSink setDelaySec(Long delaySec) {
            this.delaySec = delaySec;
            return this;
        }
        public Long getDelaySec() {
            return this.delaySec;
        }

        public OSSExportConfigurationSink setDelaySeconds(Long delaySeconds) {
            this.delaySeconds = delaySeconds;
            return this;
        }
        public Long getDelaySeconds() {
            return this.delaySeconds;
        }

        public OSSExportConfigurationSink setEnableDynamicPartition(Boolean enableDynamicPartition) {
            this.enableDynamicPartition = enableDynamicPartition;
            return this;
        }
        public Boolean getEnableDynamicPartition() {
            return this.enableDynamicPartition;
        }

        public OSSExportConfigurationSink setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public OSSExportConfigurationSink setErrorOutputPrefix(String errorOutputPrefix) {
            this.errorOutputPrefix = errorOutputPrefix;
            return this;
        }
        public String getErrorOutputPrefix() {
            return this.errorOutputPrefix;
        }

        public OSSExportConfigurationSink setPathFormat(String pathFormat) {
            this.pathFormat = pathFormat;
            return this;
        }
        public String getPathFormat() {
            return this.pathFormat;
        }

        public OSSExportConfigurationSink setPathFormatType(String pathFormatType) {
            this.pathFormatType = pathFormatType;
            return this;
        }
        public String getPathFormatType() {
            return this.pathFormatType;
        }

        public OSSExportConfigurationSink setPrefix(String prefix) {
            this.prefix = prefix;
            return this;
        }
        public String getPrefix() {
            return this.prefix;
        }

        public OSSExportConfigurationSink setRoleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }
        public String getRoleArn() {
            return this.roleArn;
        }

        public OSSExportConfigurationSink setSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }
        public String getSuffix() {
            return this.suffix;
        }

        public OSSExportConfigurationSink setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

}
