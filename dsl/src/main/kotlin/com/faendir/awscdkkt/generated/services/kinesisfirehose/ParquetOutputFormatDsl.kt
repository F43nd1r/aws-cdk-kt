package com.faendir.awscdkkt.generated.services.kinesisfirehose

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.kinesisfirehose.ParquetOutputFormat

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildParquetOutputFormat(initializer: @AwsCdkDsl ParquetOutputFormat.Builder.() -> Unit = {}): ParquetOutputFormat = ParquetOutputFormat.Builder.create().apply(initializer).build()
