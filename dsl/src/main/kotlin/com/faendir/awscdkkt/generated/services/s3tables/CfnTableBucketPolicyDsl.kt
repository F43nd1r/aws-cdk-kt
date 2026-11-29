package com.faendir.awscdkkt.generated.services.s3tables

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.s3tables.CfnTableBucketPolicy
import software.amazon.awscdk.services.s3tables.CfnTableBucketPolicyProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnTableBucketPolicy(
  id: String,
  props: CfnTableBucketPolicyProps,
  initializer: @AwsCdkDsl CfnTableBucketPolicy.() -> Unit = {},
): CfnTableBucketPolicy = CfnTableBucketPolicy(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnTableBucketPolicy(id: String, initializer: @AwsCdkDsl CfnTableBucketPolicy.Builder.() -> Unit = {}): CfnTableBucketPolicy = CfnTableBucketPolicy.Builder.create(this, id).apply(initializer).build()
