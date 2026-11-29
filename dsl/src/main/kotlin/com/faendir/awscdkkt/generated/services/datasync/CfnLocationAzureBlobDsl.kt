package com.faendir.awscdkkt.generated.services.datasync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.datasync.CfnLocationAzureBlob
import software.amazon.awscdk.services.datasync.CfnLocationAzureBlobProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnLocationAzureBlob(
  id: String,
  props: CfnLocationAzureBlobProps,
  initializer: @AwsCdkDsl CfnLocationAzureBlob.() -> Unit = {},
): CfnLocationAzureBlob = CfnLocationAzureBlob(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnLocationAzureBlob(id: String, initializer: @AwsCdkDsl CfnLocationAzureBlob.Builder.() -> Unit = {}): CfnLocationAzureBlob = CfnLocationAzureBlob.Builder.create(this, id).apply(initializer).build()
