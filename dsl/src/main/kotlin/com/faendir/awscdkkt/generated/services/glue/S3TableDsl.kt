package com.faendir.awscdkkt.generated.services.glue

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.glue.S3Table
import software.amazon.awscdk.services.glue.S3TableProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.s3Table(
  id: String,
  props: S3TableProps,
  initializer: @AwsCdkDsl S3Table.() -> Unit = {},
): S3Table = S3Table(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildS3Table(id: String, initializer: @AwsCdkDsl S3Table.Builder.() -> Unit = {}): S3Table = S3Table.Builder.create(this, id).apply(initializer).build()
