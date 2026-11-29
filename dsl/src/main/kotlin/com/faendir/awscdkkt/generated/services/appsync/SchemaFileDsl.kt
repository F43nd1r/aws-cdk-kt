package com.faendir.awscdkkt.generated.services.appsync

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.appsync.SchemaFile

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildSchemaFile(initializer: @AwsCdkDsl SchemaFile.Builder.() -> Unit = {}): SchemaFile = SchemaFile.Builder.create().apply(initializer).build()
