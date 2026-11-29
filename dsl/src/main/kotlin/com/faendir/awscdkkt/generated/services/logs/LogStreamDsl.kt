package com.faendir.awscdkkt.generated.services.logs

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.logs.LogStream
import software.amazon.awscdk.services.logs.LogStreamProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.logStream(
  id: String,
  props: LogStreamProps,
  initializer: @AwsCdkDsl LogStream.() -> Unit = {},
): LogStream = LogStream(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildLogStream(id: String, initializer: @AwsCdkDsl LogStream.Builder.() -> Unit = {}): LogStream = LogStream.Builder.create(this, id).apply(initializer).build()
