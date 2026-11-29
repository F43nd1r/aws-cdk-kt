package com.faendir.awscdkkt.generated.services.dynamodb

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Unit
import software.amazon.awscdk.services.dynamodb.TableOptions

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildTableOptions(initializer: @AwsCdkDsl TableOptions.Builder.() -> Unit = {}): TableOptions = TableOptions.Builder().apply(initializer).build()
